package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.session.ServerStatusDto
import io.github.hvtklab.heroai.contract.social.journal.SocialEventDto
import kotlinx.serialization.Serializable

@Serializable
data class SocialOverviewDto(
    val status: ServerStatusDto,
    val relationships: List<SocialRelationshipDto> = emptyList(),
    val recentEvents: List<SocialEventDto> = emptyList(),
    val isCrush: Boolean = false,
    val crushHeroIds: List<HeroId> = emptyList(),
)
