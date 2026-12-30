package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/** Role of the target. SIBLING keeps membership when a more specific label is unavailable. */
@Serializable
enum class SiblingRole { BROTHER, SISTER, SIBLING }
