package io.github.hvtklab.heroai.contract.social.lookup

import io.github.hvtklab.heroai.contract.hero.HeroRef
import kotlinx.serialization.Serializable

/** One deduplicated connection row for a partner in Social Lookup. */
@Serializable
data class SocialLookupRowDto(
    val partner: HeroRef,
    val partnerStatus: LookupPartnerStatus = LookupPartnerStatus.ACTIVE,
    val score: SocialLookupScoreDto? = null,
    val filters: Set<LookupFilter> = emptySet(),
    val facts: List<LookupFactDto> = emptyList(),
)
