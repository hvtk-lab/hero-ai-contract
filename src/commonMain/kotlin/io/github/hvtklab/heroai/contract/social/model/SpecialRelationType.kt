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
    LOVER,
    SPOUSE,
}
