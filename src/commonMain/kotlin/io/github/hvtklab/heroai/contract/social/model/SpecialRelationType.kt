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
    ;

    val isBloodRelative: Boolean
        get() = this == FATHER || this == MOTHER || this == CHILD || this == BROTHER || this == SISTER

    val isRomantic: Boolean
        get() = this == BELOVED || this == LOVER || this == SPOUSE

    val isSworn: Boolean
        get() = this == SWORN_BOND

    fun toBondTypeOrNull(): BondType? = when (this) {
        SWORN_BOND -> BondType.SWORN_BOND
        BELOVED -> BondType.BELOVED
        LOVER -> BondType.LOVER
        SPOUSE -> BondType.SPOUSE
        FATHER, MOTHER, CHILD, BROTHER, SISTER -> null
    }
}
