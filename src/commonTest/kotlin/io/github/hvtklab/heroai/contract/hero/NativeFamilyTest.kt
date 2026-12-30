package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class NativeFamilyTest {
    private fun roundTrip(json: String): String =
        ContractJson.encodeToString(ContractJson.decodeFromString<NativeSocialSnapshot>(json))

    @Test
    fun failedLiveReadPreservesScenarioAndOtherSlots() {
        val full = """{"scenarioFamily":{"fathers":["parent-B"]},"liveFamily":{"fathers":["parent-B"]}}"""
        assertEquals(full, roundTrip(full))
        val partial = """{"scenarioFamily":{"fathers":["parent-B"]},"liveFamily":{"fathers":null,"mothers":[]}}"""
        assertEquals(partial.replace("\"fathers\":null,", ""), roundTrip(partial))
    }

    @Test
    fun conflictsUnknownSpecificityAndZeroSurvive() {
        val json = """{"liveFamily":{"fathers":["b","c"],"children":["b"],"siblings":{"b":"SIBLING","d":"SISTER","e":"BROTHER"},"unknownRoleCodes":{"u":0}}}"""
        assertEquals(json, roundTrip(json))
    }

    @Test
    fun legacyRolesSupplyNoFamilySource() {
        val legacy = """{"specialRelations":{"b":"FATHER","c":"SWORN_BOND"}}"""
        assertEquals(legacy, roundTrip(legacy))
        assertEquals("{}", roundTrip("""{"liveFamily":null,"scenarioFamily":null}"""))
    }

    @Test
    fun neitherSourceAllowsSelfReferences() {
        for (source in listOf("scenarioFamily", "liveFamily")) {
            for (slot in listOf(""""fathers":["a"]""", """"mothers":["a"]""", """"children":["a"]""",
                """"siblings":{"a":"SIBLING"}""", """"unknownRoleCodes":{"a":13}""")) {
                assertFailsWith<IllegalArgumentException> {
                    ContractJson.decodeFromString<HeroSnapshot>(
                        """{"heroId":"a","name":"A","nativeSocial":{"$source":{$slot}}}""",
                    )
                }
            }
        }
    }
}
