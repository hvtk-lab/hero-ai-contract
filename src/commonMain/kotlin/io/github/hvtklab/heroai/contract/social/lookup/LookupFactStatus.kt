package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Freshness or observational status of one Social Lookup fact. */
@Serializable
enum class LookupFactStatus {
    /** Supported by current live evidence, active bonds, or confirmed family paths. */
    ACTIVE,

    /** Retained from an earlier live observation because the latest required read was unavailable. */
    LAST_KNOWN,

    /** Supported only by static scenario-start records; shown in Details on an otherwise visible connection. */
    AT_SCENARIO_START,
}
