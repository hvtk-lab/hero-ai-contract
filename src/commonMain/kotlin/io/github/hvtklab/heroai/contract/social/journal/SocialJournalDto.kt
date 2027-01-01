package io.github.hvtklab.heroai.contract.social.journal

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.social.lookup.SocialLookupDto
import kotlinx.serialization.Serializable

/** Response projection for `GET/POST /api/v1/social/journal`. */
@Serializable
data class SocialJournalDto(
    val lookup: SocialLookupDto? = null,
    val recentEvents: List<SocialEventDto> = emptyList(),
    val isCrush: Boolean = false,
    val canMarkCrush: Boolean = false,
    val crushHeroIds: List<HeroId> = emptyList(),
)
