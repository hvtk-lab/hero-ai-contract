package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Safe coverage warning surfaced when relevant Social Lookup records are incomplete. */
@Serializable
enum class LookupCoverageNotice {
    FAMILY_INCOMPLETE,
    CLAN_INCOMPLETE,
    HOUSEHOLD_INCOMPLETE,
}
