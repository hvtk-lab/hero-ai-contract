package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationType
import kotlinx.serialization.Serializable

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val relationType: RelationType,
    val metrics: RelationMetrics,
    val relationLevel: RelationLevel? = null,
)