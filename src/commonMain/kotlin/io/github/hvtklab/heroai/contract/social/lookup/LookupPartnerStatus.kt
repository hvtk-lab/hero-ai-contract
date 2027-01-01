package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** World-truth lifecycle state of a real officer shown in Social Lookup. */
@Serializable
enum class LookupPartnerStatus {
    ACTIVE,
    DECEASED,
    NOT_IN_PLAY,
}
