package io.github.hvtklab.heroai.contract.social.model

import io.github.hvtklab.heroai.contract.ContractJson
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlin.test.Test
import kotlin.test.assertEquals

class FamilyEvidenceSourceTest {
    @Test
    fun encodesAndDecodesStableEnumNames() {
        val expected = mapOf(
            FamilyEvidenceSource.SCENARIO to "\"SCENARIO\"",
            FamilyEvidenceSource.LIVE to "\"LIVE\"",
            FamilyEvidenceSource.CURATED_HISTORICAL to "\"CURATED_HISTORICAL\"",
        )
        for ((source, json) in expected) {
            assertEquals(json, ContractJson.encodeToString(source))
            assertEquals(source, ContractJson.decodeFromString<FamilyEvidenceSource>(json))
        }
        assertEquals(expected.keys, FamilyEvidenceSource.entries.toSet())
    }
}
