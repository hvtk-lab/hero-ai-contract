package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Filter tab matching one Social Lookup connection row. */
@Serializable
enum class LookupFilter {
    ALL,
    BONDS,
    FAMILY,
    CLAN,
    HOUSEHOLD,
    HOSTILE,
}
