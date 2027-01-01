package io.github.hvtklab.heroai.contract.social.lookup

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/** Viewer-scoped Social Lookup projection for one selected officer at the campaign's current cutoff day. */
@Serializable
data class SocialLookupDto(
    val selectedHeroId: HeroId,
    val viewerHeroId: HeroId,
    val rows: List<SocialLookupRowDto> = emptyList(),
    val coverageNotices: List<LookupCoverageNotice> = emptyList(),
)
