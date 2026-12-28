package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/**
 * Derived extended kinship label from the viewer's perspective (for example `GRANDPARENT` means
 * the partner is the viewer's grandparent). Keeps [RelationStage] and [RelationPath] strictly 1:1
 * with native game codes while exposing richer kinship context in UI DTOs.
 */
@Serializable
enum class KinshipKind {
    GRANDPARENT,
    GRANDCHILD,
    UNCLE_AUNT,
    NEPHEW_NIECE,
    STEP_PARENT,
    STEP_CHILD,
    FIRST_COUSIN,
    PARENT_IN_LAW,
    CHILD_IN_LAW,
    CLANMATE,
}
