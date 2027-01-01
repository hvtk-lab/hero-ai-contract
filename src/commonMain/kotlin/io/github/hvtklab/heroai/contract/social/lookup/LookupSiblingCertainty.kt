package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Confirmed full vs. half sibling classification; omitted when unresolved. */
@Serializable
enum class LookupSiblingCertainty {
    FULL,
    HALF,
}
