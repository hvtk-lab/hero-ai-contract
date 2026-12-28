package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.social.model.BondType
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Instructs the bridge to revoke an invalid non-spouse bond (such as a kin/same-clan `SWORN_BOND`,
 * `BELOVED`, or `LOVER` formed in an older save) from live native storage.
 */
@Serializable
@SerialName("revoke_relation")
data class RevokeRelationCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val relation: BondType,
) : ServerCommand
