package io.github.hvtklab.heroai.contract.hero

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/**
 * Native observations owned by the enclosing hero. The session identifies the player.
 * A null collection means unavailable. A present collection is complete for this owner.
 */
@Serializable
data class NativeSocialDto(
    val playerProgress: NativePlayerProgressDto? = null,
    val outgoingLevels: Map<HeroId, Int>? = null,
    val rolesByPartner: Map<HeroId, Set<NativePartnerRole>>? = null,
)

/**
 * Complements HeroSnapshot.playerRelation and nativePlayerMetrics on a non-player row.
 * Preserve raw codes including unknown stages. Never derive these from the metrics.
 */
@Serializable
data class NativePlayerProgressDto(
    val stageCode: Int,
    val level: Int,
    val total: Int,
)

/** Role of the partner relative to the owner, independent of the numeric level. */
@Serializable
enum class NativePartnerRole {
    FATHER, MOTHER, CHILD, BROTHER, SISTER, SPOUSE, SWORN, LOVER,
}
