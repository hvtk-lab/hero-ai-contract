package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class RelationType {
    HOSTILE,
    STRANGER,
    ACQUAINTED,
    FRIEND,
    RELATIVE,
    BROTHER,
    SISTER,
    CHILDREN,
    FATHER,
    MOTHER,
    SWORN_SIBLING,
    LOVER,
    SPOUSE,
}
