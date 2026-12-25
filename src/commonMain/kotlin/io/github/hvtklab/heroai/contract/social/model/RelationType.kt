package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class RelationType {
    HOSTILE,
    STRANGER,
    ACQUAINTED,
    FRIEND,
    SWORN_BOND,
    BROTHER,
    SISTER,
    CHILDREN,
    FATHER,
    MOTHER,
    /** Official unmarried romantic partner (native stage `GIRLFRIEND`, "Beloved" / 恋人). */
    BELOVED,
    /** Extramarital romantic partner / affair (native stage `LOVER`, "Lover" / 情人). */
    LOVER,
    SPOUSE,
}