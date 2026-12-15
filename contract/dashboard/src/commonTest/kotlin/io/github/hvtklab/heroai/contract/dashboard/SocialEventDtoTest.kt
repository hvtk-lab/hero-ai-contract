package io.github.hvtklab.heroai.contract.dashboard

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SocialEventDtoTest {
    @Test
    fun roundTripsWithPrimaryReasonAndDetails() {
        val event = SocialEventDto(
            id = 42L,
            date = GameDate(year = 190, month = 5, day = 12),
            category = "MILESTONE",
            description = "Liu Bei and Guan Yu swore an oath of brotherhood.",
            localizedDescription = LocalizedText("journal.sworn", fallbackText = "Liu Bei and Guan Yu swore an oath of brotherhood."),
            primaryReasonCode = "SWORN_FORMED",
            reasonDetails = listOf("points=1120", "compat=28"),
        )

        val encoded = ContractJson.encodeToString(event)
        val decoded = ContractJson.decodeFromString<SocialEventDto>(encoded)
        assertEquals(event, decoded)
    }

    @Test
    fun deserializesLegacyPayloadWithoutReasonFields() {
        val legacyJson = """
            {
              "id": 7,
              "date": { "year": 190, "month": 3, "day": 15 },
              "category": "SOCIAL",
              "description": "Legacy event"
            }
        """.trimIndent()

        val decoded = ContractJson.decodeFromString<SocialEventDto>(legacyJson)
        assertEquals(7L, decoded.id)
        assertEquals("Legacy event", decoded.description)
        assertNull(decoded.primaryReasonCode)
        assertEquals(emptyList(), decoded.reasonDetails)
    }
}
