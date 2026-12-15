package io.github.hvtklab.heroai.contract.social.journal

import io.github.hvtklab.heroai.contract.ContractJson
import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.i18n.LocalizedText
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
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
            primaryReason = SocialReasonDto(ReasonCode("SWORN_FORMED"), mapOf("points" to "1120")),
            reasonDetails = listOf(SocialReasonDto(ReasonCode("COMPAT_DRIVER"), mapOf("compat" to "28"))),
        )

        val encoded = ContractJson.encodeToString(event)
        val decoded = ContractJson.decodeFromString<SocialEventDto>(encoded)
        assertEquals(event, decoded)
    }

    @Test
    fun rejectsDetailsRepeatingPrimaryCode() {
        val code = ReasonCode("SWORN_FORMED")
        assertFailsWith<IllegalArgumentException> {
            SocialEventDto(
                id = 1L,
                date = GameDate(year = 190, month = 5, day = 12),
                category = "MILESTONE",
                description = "x",
                primaryReason = SocialReasonDto(code),
                reasonDetails = listOf(SocialReasonDto(code)),
            )
        }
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
        assertNull(decoded.primaryReason)
        assertEquals(emptyList(), decoded.reasonDetails)
    }
}
