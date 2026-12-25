package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/** Partner's role relative to the owner. BROTHER denotes kinship. */
@Serializable
enum class SpecialRelationType {
    FATHER,
    MOTHER,
    CHILD,
    BROTHER,
    SISTER,
    SWORN_BOND,
    /** Official unmarried romantic partner (native stage `GIRLFRIEND`, "Beloved" / 恋人). */
    BELOVED,
    /** Extramarital romantic partner / affair (native stage `LOVER`, "Lover" / 情人), or unclassified romance dictionary entry. */
    LOVER,
    SPOUSE,
}
