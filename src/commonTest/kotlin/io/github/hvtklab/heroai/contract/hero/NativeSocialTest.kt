package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.event.DayTickEvent
import io.github.hvtklab.heroai.contract.social.model.FamilyRole
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationPath
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.RelationType
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerMetrics
import io.github.hvtklab.heroai.contract.social.observation.NativePlayerRelationship
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlinx.serialization.SerializationException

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
            """{"outgoingLevels":null,"familyRoles":null,"swornBonds":null,"playerRelationship":null}""",
        )
        assertEquals(NativeSocialSnapshot(), unavailable)
        assertEquals("{}", ContractJson.encodeToString(unavailable))
        val json = """{"outgoingLevels":{"b":"UNACQUAINTED"},"familyRoles":{},"swornBonds":[],"romanticBonds":[],"spouses":[]}"""
        val read = ContractJson.decodeFromString<NativeSocialSnapshot>(json)
        assertEquals(RelationLevel.UNACQUAINTED, read.outgoingLevels?.get(b))
        assertEquals(json, ContractJson.encodeToString(read))
    }

    @Test
    fun familyRoleIsScalarAndRelativeToTheOwner() {
        val json = """{"familyRoles":{"a":"FATHER","b":"CHILD"}}"""
        val snapshot = ContractJson.decodeFromString<NativeSocialSnapshot>(json)
        assertEquals(mapOf(a to FamilyRole.FATHER, b to FamilyRole.CHILD), snapshot.familyRoles)
        assertEquals(json, ContractJson.encodeToString(snapshot))
    }

    @Test
    fun rejectArrayValuedFamilyRoles() {
        for (roles in listOf("""["FATHER"]""", """["FATHER","BROTHER"]""", "[]")) {
            assertFailsWith<SerializationException> {
                ContractJson.decodeFromString<NativeSocialSnapshot>("""{"familyRoles":{"b":$roles}}""")
            }
        }
    }

    @Test
    fun independentSourcesDoNotSynthesizeReverseLevelsOrRoles() {
        val rows = listOf(
            HeroSnapshot(a, "A", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = mapOf(b to RelationLevel.ANTAGONISTIC),
                romanticBonds = setOf(b), spouses = emptySet(),
            )),
            HeroSnapshot(b, "B", nativeSocial = NativeSocialSnapshot(
                outgoingLevels = emptyMap(), swornBonds = setOf(a),
                playerRelationship = NativePlayerRelationship(
                    RelationType.STRANGER, RelationStage.NONE,
                    RelationLevel.ANTAGONISTIC, NativePlayerMetrics(-350, 0, 0, 0), -340,
                ),
            )),
        )
        val decoded = ContractJson.decodeFromString<List<HeroSnapshot>>(ContractJson.encodeToString(rows))
        assertEquals(rows, decoded)
        assertNull(decoded.last().nativeSocial!!.outgoingLevels!![a])
    }

    @Test
    fun playerObservationRequiresAllFieldsAndPreservesUnknownNumbers() {
        val metrics = """{"favor":0,"respect":0,"gratitude":0,"approval":0}"""
        val json = """{"type":"STRANGER","stage":"UNKNOWN","unknownStageCode":99,"unknownLevelCode":8,"metrics":$metrics,"total":123}"""
        val read = ContractJson.decodeFromString<NativePlayerRelationship>(json)
        assertNull(read.stage.path)
        assertNull(read.level)
        assertEquals(99, read.unknownStageCode)
        assertEquals(8, read.unknownLevelCode)
        assertEquals(read, ContractJson.decodeFromString<NativePlayerRelationship>(ContractJson.encodeToString(read)))
        assertFailsWith<SerializationException> {
            ContractJson.decodeFromString<NativePlayerRelationship>(json.replace(metrics, """{"favor":0}"""))
        }
        assertFailsWith<IllegalArgumentException> { read.copy(unknownStageCode = null) }
        assertFailsWith<IllegalArgumentException> { read.copy(unknownLevelCode = null) }
        assertFailsWith<IllegalArgumentException> { read.copy(level = RelationLevel.FRIEND) }
        assertFailsWith<IllegalArgumentException> { read.copy(stage = RelationStage.FRIEND) }
    }

    @Test
    fun outgoingLevelSourceKeepsUnmappedEntriesWithoutInventingATier() {
        val unknown = mapOf(b to 98)
        val snapshot = NativeSocialSnapshot(outgoingLevels = emptyMap(), unknownOutgoingLevelCodes = unknown)
        assertEquals(snapshot, ContractJson.decodeFromString<NativeSocialSnapshot>(ContractJson.encodeToString(snapshot)))
        assertFailsWith<IllegalArgumentException> { snapshot.copy(outgoingLevels = null) }
        assertFailsWith<IllegalArgumentException> { snapshot.copy(outgoingLevels = mapOf(b to RelationLevel.FRIEND)) }
        assertFailsWith<IllegalArgumentException> { HeroSnapshot(b, "B", nativeSocial = snapshot) }
    }

    @Test
    fun stageNamesCarryThePathWithoutAnExtraWireField() {
        assertEquals(18, RelationStage.entries.count { it.path != null })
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
            NativeSocialSnapshot(outgoingLevels = mapOf(a to RelationLevel.UNACQUAINTED)),
            NativeSocialSnapshot(familyRoles = mapOf(a to FamilyRole.CHILD)),
            NativeSocialSnapshot(swornBonds = setOf(a)),
            NativeSocialSnapshot(romanticBonds = setOf(a)),
            NativeSocialSnapshot(spouses = setOf(a)),
        )) {
            assertFailsWith<IllegalArgumentException> { HeroSnapshot(a, "A", nativeSocial = source) }
        }
    }
}
