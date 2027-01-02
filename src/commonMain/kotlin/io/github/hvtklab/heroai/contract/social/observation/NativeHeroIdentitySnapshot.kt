package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/**
 * Verified native historical-to-runtime hero identity replacements (`FDJBDOAONLG.GNHKEFIMIMC`, M2 F1).
 *
 * - `DayTickEvent.heroIdentities == null` (or omitted): unavailable read; never closes prior aliases.
 * - `NativeHeroIdentitySnapshot(emptyMap())`: confirmed empty read after world readiness.
 * - Non-empty [replacements]: complete snapshot of `historicalId -> runtimeId` mappings at this tick.
 *
 * Rejects blank IDs at construction/decode time; semantic anomalies (self-maps, cycles, chains,
 * duplicate targets) are quarantined deterministically in the Server resolver without corrupting
 * valid entries in the same snapshot.
 */
@Serializable
data class NativeHeroIdentitySnapshot(
    val replacements: Map<HeroId, HeroId>,
) {
    init {
        for ((historical, runtime) in replacements) {
            require(historical.value.isNotBlank() && runtime.value.isNotBlank()) {
                "hero identity replacement IDs must not be blank"
            }
        }
    }
}
