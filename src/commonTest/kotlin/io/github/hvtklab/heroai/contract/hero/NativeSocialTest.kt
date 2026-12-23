package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.event.DayTickEvent
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationPath
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.RelationType
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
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
            """{"outgoingLevels":null,"specialRelations":null,"playerRelationship":null}""",
        )
        assertEquals(NativeSocialSnapshot(), unavailable)
        assertEquals("{}", ContractJson.encodeToString(unavailable))
        val json = """{"outgoingLevels":{"b":{"level":"UNACQUAINTED"}},"specialRelations":{}}"""
        val read = ContractJson.decodeFromString<NativeSocialSnapshot>(json)
        assertEquals(RelationLevel.UNACQUAINTED, read.outgoingLevels?.get(b)?.level)
        assertEquals(json, ContractJson.encodeToString(read))
    }

    @Test
    fun specialRelationIsScalarAndRelativeToTheOwner() {
        val json = """{"specialRelations":{"a":"FATHER","b":"CHILD"}}"""
        val snapshot = ContractJson.decodeFromString<NativeSocialSnapshot>(json)
        assertEquals(mapOf(a to SpecialRelationType.FATHER, b to SpecialRelationType.CHILD), snapshot.specialRelations)
        assertEquals(json, ContractJson.encodeToString(snapshot))
    }

    @Test
    fun rejectArrayValuedSpecialRelations() {
        for (roles in listOf("""["FATHER"]""", """["FATHER","BROTHER"]""", "[]")) {
            assertFailsWith<SerializationException> {
                ContractJson.decodeFromString<NativeSocialSnapshot>("""{"specialRelations":{"b":$roles}}""")
            }
        }
    }

    @Test
    fun independentSourcesDoNotSynthesizeReverseLevelsOrRoles() {
        val rows = listOf(
            HeroSnapshot(a, "A", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = mapOf(b to NativeRelationLevel(RelationLevel.ANTAGONISTIC)),
                specialRelations = mapOf(b to SpecialRelationType.FATHER),
            )),
            HeroSnapshot(b, "B", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = emptyMap(), specialRelations = emptyMap(),
                playerRelationship = NativePlayerRelationship(
                    RelationType.STRANGER, NativeRelationStage(RelationStage.NONE),
                    NativeRelationLevel(RelationLevel.ANTAGONISTIC), NativePlayerMetrics(-350, 0, 0, 0), -340,
                ),
            )),
        )
        val decoded = ContractJson.decodeFromString<List<HeroSnapshot>>(ContractJson.encodeToString(rows))
        assertEquals(rows, decoded)
        assertNull(decoded.last().nativeSocial!!.outgoingLevels!![a])
        assertNull(decoded.last().nativeSocial!!.specialRelations!![a])
    }

    @Test
    fun playerObservationRequiresAllFieldsAndPreservesUnknownNumbers() {
        val metrics = """{"favor":0,"respect":0,"gratitude":0,"approval":0}"""
        val json = """{"type":"STRANGER","stage":{"unknownCode":99},"level":{"unknownCode":8},"metrics":$metrics,"total":123}"""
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
            NativeSocialSnapshot(specialRelations = mapOf(a to SpecialRelationType.CHILD)),
        )) {
            assertFailsWith<IllegalArgumentException> { HeroSnapshot(a, "A", nativeSocial = source) }
        }
    }
}
