package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

@Serializable
enum class RelationType {
    STRANGER,
    ACQUAINTED,
    FRIEND,
    HOSTILE,
    SWORN_SIBLING,
    LOVER,
    SPOUSE,
    FATHER,
    MOTHER,
    CHILDREN,
    SIBLING,
    RELATIVE,
}
