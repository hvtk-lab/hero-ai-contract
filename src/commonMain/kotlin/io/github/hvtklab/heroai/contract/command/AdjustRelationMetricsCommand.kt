package io.github.hvtklab.heroai.contract.command

import io.github.hvtklab.heroai.contract.social.model.HeroPair
import io.github.hvtklab.heroai.contract.social.model.RelationMetrics
import io.github.hvtklab.heroai.contract.common.id.CommandId
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Requests the game bridge to adjust the four game-native relation metrics for [pair].
 *
 * Boundary invariant:
 * - Emitted only for Player<->NPC pairs (the game has no native metric store for NPC<->NPC,
 *   which is managed exclusively by `hero-ai-server`). [pair] is retained so the wire shape stays
 *   forward-compatible if the game ever adds NPC<->NPC metrics.
 * - [delta] carries independent target deltas; `game-bridge` applies `respect`/`gratitude`/`approval`
 *   first (subject to personality caps and automatic favor coupling) and applies only the remaining
 *   `favor` delta to avoid double-counting.
 */
@Serializable
@SerialName("adjust_relation_metrics")
data class AdjustRelationMetricsCommand(
    override val commandId: CommandId,
    val pair: HeroPair,
    val delta: RelationMetrics = RelationMetrics(),
) : ServerCommand
