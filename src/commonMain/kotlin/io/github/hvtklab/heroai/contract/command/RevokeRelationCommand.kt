package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Instructs the bridge to revoke an invalid NPC-to-NPC non-spouse bond (`SWORN_BOND`, `BELOVED`, or
 * `LOVER`) caused by confirmed kinship in a legacy save. `SPOUSE` and player-involved pairs are never revoked.
 *
 * Optional [restoredLevelAToB] / [restoredLevelBToA] restore directional friendship tiers for extended or
 * curated kinship pairs so they do not drop to unacquainted; first-class native kinship leaves both `null`.
 */
@Serializable
@SerialName("revoke_relation")
data class RevokeRelationCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val relation: BondType,
    val restoredLevelAToB: RelationLevel? = null,
    val restoredLevelBToA: RelationLevel? = null,
    /** Opaque Bridge capture identity. Absent on older peers, which cannot authorize a native repair. */
    val repairSnapshotId: String? = null,
) : ServerCommand {
    init {
        require(relation != BondType.SPOUSE) {
            "RevokeRelationCommand cannot revoke SPOUSE bonds (D3 = A)"
        }
    }
}
