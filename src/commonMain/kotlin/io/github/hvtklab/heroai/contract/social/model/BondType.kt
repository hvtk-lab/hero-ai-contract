package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/** Mutable social bond that can be established or changed during play via `SetRelationCommand` or `RevokeRelationCommand`. */
@Serializable
enum class BondType {
    SWORN_BOND,

    /** Official unmarried romantic partner (native stage `GIRLFRIEND`, "Beloved" / 恋人). */
    BELOVED,

    /** Extramarital romantic partner / affair (native stage `LOVER`, "Lover" / 情人). */
    LOVER,
    SPOUSE,
}
