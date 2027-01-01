package io.github.hvtklab.heroai.contract.session

/**
 * Wire protocol version enforced at the Bridge <-> Server handshake (`/ready` and `/api/v1/session/sync`).
 *
 * Bump only when a breaking HTTP wire contract change requires matched Bridge and Server builds.
 * [BridgeSyncSessionRequest.schemaVersion] intentionally retains legacy default `1` so older
 * clients omitting `schemaVersion` are rejected rather than silently upgraded.
 */
object ContractProtocol {
    const val VERSION: Int = 2
}
