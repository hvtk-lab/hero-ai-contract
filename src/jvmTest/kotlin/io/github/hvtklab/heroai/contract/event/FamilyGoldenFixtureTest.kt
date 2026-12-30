package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.ContractJsonPretty
import io.github.hvtklab.heroai.contract.GoldenFixtureAssertions.assertMatchesGoldenFixture
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.CampaignKey
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.social.model.SiblingRole
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import io.github.hvtklab.heroai.contract.social.observation.NativeFamilySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeSocialSnapshot
import kotlin.test.Test

class FamilyGoldenFixtureTest {
    @Test
    fun directedFamilyReplay() {
        val child = HeroId("child-A")
        val father = HeroId("parent-B")
        val scenario = NativeFamilySnapshot(fathers = setOf(father))
        fun tick(day: Int, fathers: Set<HeroId>?) = DayTickEvent(
            GameDate(0, 4, day),
            listOf(
                HeroSnapshot(child, "A", nativeSocial = NativeSocialSnapshot(
                    specialRelations = mapOf(father to SpecialRelationType.FATHER),
                    scenarioFamily = scenario,
                    liveFamily = NativeFamilySnapshot(
                        fathers = fathers,
                        mothers = emptySet(),
                        siblings = mapOf(HeroId("sibling-C") to SiblingRole.SIBLING),
                        unknownRoleCodes = mapOf(HeroId("other-D") to 0),
                    ),
                )),
                HeroSnapshot(father, "B", nativeSocial = NativeSocialSnapshot(
                    liveFamily = NativeFamilySnapshot(children = setOf(child)),
                )),
            ),
        )
        val batch = BridgeSendEventsRequest(
            campaignKey = CampaignKey("example"),
            events = listOf(tick(7, setOf(father)), tick(8, null), tick(9, emptySet())),
            sessionEpoch = 1,
            batchSequence = 1,
        )
        assertMatchesGoldenFixture(
            "family-replay.json", batch,
            encode = { ContractJsonPretty.encodeToString(it) },
            decode = { ContractJsonPretty.decodeFromString<BridgeSendEventsRequest>(it) },
        )
    }
}
