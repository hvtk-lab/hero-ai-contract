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
    LOVER,
    SPOUSE,
}