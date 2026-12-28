package io.github.hvtklab.heroai.contract.social.overview

import io.github.hvtklab.heroai.contract.hero.HeroRef
import io.github.hvtklab.heroai.contract.social.model.KinshipKind
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.social.model.RelationStage
import io.github.hvtklab.heroai.contract.social.model.SpecialRelationType
import kotlinx.serialization.Serializable

@Serializable
data class SocialRelationshipDto(
    val heroA: HeroRef,
    val heroB: HeroRef,
    val metrics: RelationMetrics,
    val specialRole: SpecialRelationType? = null,
    val relationStage: RelationStage? = null,
    val relationLevel: RelationLevel? = null,
    val kinshipKind: KinshipKind? = null,
)