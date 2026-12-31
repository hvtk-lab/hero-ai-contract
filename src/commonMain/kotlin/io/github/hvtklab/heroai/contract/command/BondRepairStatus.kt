package io.github.hvtklab.heroai.contract.command

import kotlinx.serialization.Serializable

/** Explicit Bridge verification outcome for a kinship bond repair command (`#68`, R3). */
@Serializable
enum class BondRepairStatus {
    /** Requested bond was removed on both sides, protected roles survived, and requested levels match. */
    APPLIED,

    /** Requested bond was already absent on both sides with protected roles intact (idempotent). */
    ALREADY_APPLIED,

    /** Command no longer matches current timeline/role/bond instance and was stopped without mutation. */
    SUPERSEDED,

    /** Only partial work succeeded or readback verification failed; retry safe remaining work after fresh read. */
    INCOMPLETE,

    /** Pre-mutation guard (player, spouse, shared child, or capability) prevented any write or level change. */
    SKIPPED_PROTECTED,
}
