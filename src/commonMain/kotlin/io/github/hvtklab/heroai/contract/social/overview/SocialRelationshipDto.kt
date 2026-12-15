package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.model.HeroRelationLevel
import io.github.hvtklab.heroai.contract.social.model.HeroRelationType
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import kotlinx.serialization.Serializable

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val relationType: HeroRelationType,
    val metrics: RelationMetrics,
    val relationLevel: HeroRelationLevel? = null,
)