package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.lookup.LookupFactDto
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import kotlinx.serialization.Serializable

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val metrics: RelationMetrics,
    val bond: BondType? = null,
    /** Directed family facts oriented from [heroA] to [heroB], reusing Lookup vocabulary. */
    val familyFacts: List<LookupFactDto> = emptyList(),
    val relationStage: RelationStage? = null,
    val relationLevel: RelationLevel? = null,
)
