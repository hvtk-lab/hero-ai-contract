package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** High-level grouping for one supported Social Lookup explanation fact. */
@Serializable
enum class LookupFactCategory {
    BOND,
    HOSTILE,
    FAMILY,
    HOUSEHOLD,
    CLAN,
}
