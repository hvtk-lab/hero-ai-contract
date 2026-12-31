package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.common.id.CommandId
import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationLevel
import kotlinx.serialization.Serializable

/** Explicit per-command repair verification result reported by Bridge alongside command acknowledgments. */
@Serializable
data class BondRepairResult(
    val commandId: CommandId,
    val pair: HeroPair,
    val status: BondRepairStatus,
    val restoredLevelAToB: RelationLevel? = null,
    val restoredLevelBToA: RelationLevel? = null,
    val reason: String? = null,
)
