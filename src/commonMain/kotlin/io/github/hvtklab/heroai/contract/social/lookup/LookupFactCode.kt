package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Safe, player-facing role or tie code oriented from the selected officer to the partner. */
@Serializable
enum class LookupFactCode {
    SPOUSE,
    LOVER,
    BELOVED,
    SWORN_BOND,
    HOSTILE,
    FATHER,
    MOTHER,
    PARENT,
    CHILD,
    BROTHER,
    SISTER,
    SIBLING,
    GRANDPARENT,
    GRANDCHILD,
    PARENT_SIBLING,
    SIBLING_CHILD,
    FIRST_COUSIN,
    PARENT_FIRST_COUSIN,
    FIRST_COUSIN_CHILD,
    HOUSEHOLD_PRINCIPAL,
    HOUSEHOLD_RETAINER,
    BORROWED_RETAINER,
    FELLOW_RETAINER,
    CLAN_HEAD,
    CLAN_MEMBER,
    CLANMATE,
    CLAN_AFFILIATION,
}
