package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.event.DayTickEvent
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationPath
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.observation.NativeBondSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerMetrics
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerRelationship
import io.github.hvtklab.heroai.contract.social.observation.NativeRelationLevel
import io.github.hvtklab.heroai.contract.social.observation.NativeRelationStage
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject

class NativeSocialTest {
    private val a = HeroId("a")
    private val b = HeroId("b")
    private val c = HeroId("c")

    @Test
    fun legacyTickHasNoObservations() {
        val tick = ContractJson.decodeFromString<DayTickEvent>(
            """{"date":{"year":201,"month":2,"day":12},"heroes":[{"heroId":"a","name":"A"}]}""",
        )
        assertNull(tick.referencedHeroNames)
        assertNull(tick.heroes.single().nativeSocial)
        val json = ContractJson.encodeToString(tick)
        assertFalse("nativeSocial" in json)
        assertFalse("referencedHeroNames" in json)
        val names = mapOf(b to "B")
        val withRef = tick.copy(referencedHeroNames = names)
        assertEquals(withRef, ContractJson.decodeFromString<DayTickEvent>(ContractJson.encodeToString(withRef)))
    }

    @Test
    fun omittedAndNullAreUnavailableButEmptyAndZeroAreObservations() {
        val unavailable = ContractJson.decodeFromString<NativeSocialSnapshot>(
            """{"outgoingLevels":null,"bonds":null,"playerRelationship":null}""",
        )
        assertEquals(NativeSocialSnapshot(), unavailable)
        assertEquals("{}", ContractJson.encodeToString(unavailable))

        val partialJson = """{"outgoingLevels":{"b":{"level":"UNACQUAINTED"}},"bonds":{"sworn":[],"spouse":[]}}"""
        val read = ContractJson.decodeFromString<NativeSocialSnapshot>(partialJson)
        assertEquals(RelationLevel.UNACQUAINTED, read.outgoingLevels?.get(b)?.level)
        assertEquals(emptySet(), read.bonds?.sworn)
        assertNull(read.bonds?.romance)
        assertEquals(emptySet(), read.bonds?.spouse)
        assertEquals(partialJson, ContractJson.encodeToString(read))
    }

    @Test
    fun bondSlotsAreIndependentAndExcludeLegacyKeys() {
        val allThree = NativeSocialSnapshot(
            bonds = NativeBondSnapshot(
                sworn = setOf(b),
                romance = mapOf(c to BondType.BELOVED),
                spouse = setOf(HeroId("d")),
            ),
        )
        val encoded = ContractJson.encodeToString(allThree)
        assertFalse("specialRelations" in encoded)
        assertFalse("mutableBonds" in encoded)
        assertEquals(allThree, ContractJson.decodeFromString<NativeSocialSnapshot>(encoded))

        val missingSworn = NativeBondSnapshot(romance = mapOf(c to BondType.LOVER), spouse = emptySet())
        val missingRomance = NativeBondSnapshot(sworn = setOf(b), spouse = emptySet())
        val missingSpouse = NativeBondSnapshot(sworn = emptySet(), romance = emptyMap())
        for (slotSnapshot in listOf(missingSworn, missingRomance, missingSpouse)) {
            assertEquals(
                slotSnapshot,
                ContractJson.decodeFromString<NativeBondSnapshot>(ContractJson.encodeToString(slotSnapshot)),
            )
        }
    }

    @Test
    fun romanceSlotRejectsSpouseAndSwornBond() {
        for (invalid in listOf(BondType.SPOUSE, BondType.SWORN_BOND)) {
            assertFailsWith<IllegalArgumentException> {
                NativeBondSnapshot(romance = mapOf(b to invalid))
            }
            assertFailsWith<IllegalArgumentException> {
                ContractJson.decodeFromString<NativeBondSnapshot>("""{"romance":{"b":"$invalid"}}""")
            }
        }
        assertFailsWith<IllegalArgumentException> {
            NativeBondSnapshot(romance = mapOf(b to BondType.BELOVED), unclassifiedRomance = setOf(b))
        }
        val mixed = NativeBondSnapshot(
            romance = mapOf(b to BondType.BELOVED),
            unclassifiedRomance = setOf(c),
        )
        assertEquals(mixed, ContractJson.decodeFromString<NativeBondSnapshot>(ContractJson.encodeToString(mixed)))
        val onlyUnclassified = NativeBondSnapshot(
            romance = emptyMap(),
            unclassifiedRomance = setOf(c),
        )
        assertEquals(
            onlyUnclassified,
            ContractJson.decodeFromString<NativeBondSnapshot>(ContractJson.encodeToString(onlyUnclassified)),
        )
        // R1c: Nonempty unclassifiedRomance requires a complete romance map (never null/omitted).
        assertFailsWith<IllegalArgumentException> {
            NativeBondSnapshot(romance = null, unclassifiedRomance = setOf(c))
        }
        assertFailsWith<IllegalArgumentException> {
            ContractJson.decodeFromString<NativeBondSnapshot>("""{"romance":null,"unclassifiedRomance":["c"]}""")
        }
        assertFailsWith<IllegalArgumentException> {
            ContractJson.decodeFromString<NativeBondSnapshot>("""{"unclassifiedRomance":["c"]}""")
        }
        // Empty unclassifiedRomance or both omitted remain valid.
        assertEquals(
            NativeBondSnapshot(romance = null, unclassifiedRomance = emptySet()),
            ContractJson.decodeFromString<NativeBondSnapshot>("""{"romance":null,"unclassifiedRomance":[]}"""),
        )
        assertEquals(
            NativeBondSnapshot(),
            ContractJson.decodeFromString<NativeBondSnapshot>("""{}"""),
        )
    }

    @Test
    fun independentSourcesDoNotSynthesizeReverseLevelsOrBonds() {
        val rows = listOf(
            HeroSnapshot(a, "A", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = mapOf(b to NativeRelationLevel(RelationLevel.ANTAGONISTIC)),
                bonds = NativeBondSnapshot(sworn = setOf(b)),
                liveFamily = NativeFamilySnapshot(fathers = setOf(b)),
            )),
            HeroSnapshot(b, "B", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = emptyMap(),
                bonds = NativeBondSnapshot(sworn = emptySet(), romance = emptyMap(), spouse = emptySet()),
                playerRelationship = NativePlayerRelationship(
                    NativeRelationStage(RelationStage.NONE),
                    NativeRelationLevel(RelationLevel.ANTAGONISTIC), NativePlayerMetrics(-350, 0, 0, 0), -340,
                ),
            )),
        )
        val decoded = ContractJson.decodeFromString<List<HeroSnapshot>>(ContractJson.encodeToString(rows))
        assertEquals(rows, decoded)
        assertNull(decoded.last().nativeSocial!!.outgoingLevels!![a])
        assertFalse(a in decoded.last().nativeSocial!!.bonds!!.sworn!!)
    }

    @Test
    fun playerObservationRequiresAllFieldsAndPreservesUnknownNumbers() {
        val metrics = """{"favor":0,"respect":0,"gratitude":0,"approval":0}"""
        val json = """{"stage":{"unknownCode":99},"level":{"unknownCode":8},"metrics":$metrics,"total":123}"""
        val read = ContractJson.decodeFromString<NativePlayerRelationship>(json)
        assertNull(read.stage.stage?.path)
        assertNull(read.level.level)
        assertEquals(99, read.stage.unknownCode)
        assertEquals(8, read.level.unknownCode)
        assertEquals(read, ContractJson.decodeFromString<NativePlayerRelationship>(ContractJson.encodeToString(read)))
        assertFailsWith<SerializationException> {
            ContractJson.decodeFromString<NativePlayerRelationship>(json.replace(metrics, """{"favor":0}"""))
        }
        for (field in listOf("stage", "level")) {
            assertFailsWith<SerializationException> {
                ContractJson.decodeFromString<NativePlayerRelationship>(JsonObject(ContractJson.parseToJsonElement(json).jsonObject - field).toString())
            }
        }
    }

    @Test
    fun wrappersRequireExactlyOneRepresentationOnDecode() {
        for (json in listOf("{}", """{"level":"FRIEND","unknownCode":8}""")) {
            assertFailsWith<IllegalArgumentException> { ContractJson.decodeFromString<NativeRelationLevel>(json) }
        }
        for (json in listOf("{}", """{"stage":"NONE","unknownCode":99}""")) {
            assertFailsWith<IllegalArgumentException> { ContractJson.decodeFromString<NativeRelationStage>(json) }
        }
    }

    @Test
    fun outgoingLevelsPreserveKnownAndUnknownPartnersInOneMap() {
        val json = """{"outgoingLevels":{"a":{"level":"FRIEND"},"b":{"unknownCode":98}}}"""
        val snapshot = ContractJson.decodeFromString<NativeSocialSnapshot>(json)
        assertEquals(NativeRelationLevel(RelationLevel.FRIEND), snapshot.outgoingLevels?.get(a))
        assertEquals(NativeRelationLevel(unknownCode = 98), snapshot.outgoingLevels?.get(b))
        assertEquals(json, ContractJson.encodeToString(snapshot))
        assertFailsWith<IllegalArgumentException> { HeroSnapshot(b, "B", nativeSocial = snapshot) }
    }

    @Test
    fun stageNamesCarryThePathWithoutAnExtraWireField() {
        assertEquals(18, RelationStage.entries.size)
        assertEquals(RelationPath.OPPOSITE_SEX_FRIENDSHIP, RelationStage.OPPOSITE_SEX_GOOD_FRIEND.path)
        assertEquals(RelationPath.FRIENDSHIP, RelationStage.GOOD_FRIEND.path)
        assertEquals(RelationPath.SWORN_BROTHERHOOD, RelationStage.BROTHER.path)
        assertEquals(RelationPath.BLOOD_RELATION, RelationStage.SAME_BLOOD.path)
        for (stage in RelationStage.entries) {
            assertEquals("\"$stage\"", ContractJson.encodeToString(stage))
        }
    }

    @Test
    fun rejectSelfReferencesForEverySource() {
        for (source in listOf(
            NativeSocialSnapshot(outgoingLevels = mapOf(a to NativeRelationLevel(RelationLevel.UNACQUAINTED))),
            NativeSocialSnapshot(bonds = NativeBondSnapshot(sworn = setOf(a))),
            NativeSocialSnapshot(bonds = NativeBondSnapshot(romance = mapOf(a to BondType.BELOVED))),
            NativeSocialSnapshot(bonds = NativeBondSnapshot(spouse = setOf(a))),
            NativeSocialSnapshot(bonds = NativeBondSnapshot(romance = emptyMap(), unclassifiedRomance = setOf(a))),
        )) {
            assertFailsWith<IllegalArgumentException> { HeroSnapshot(a, "A", nativeSocial = source) }
        }
    }
}
