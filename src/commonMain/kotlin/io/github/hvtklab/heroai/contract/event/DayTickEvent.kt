package io.github.hvtklab.heroai.contract.event

import io.github.hvtklab.heroai.contract.common.GameDate
import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.common.id.HeroId
import io.github.hvtklab.heroai.contract.hero.HeroSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeClanSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeHeroIdentitySnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeHouseholdSnapshot
import io.github.hvtklab.heroai.contract.social.observation.NativeScenarioProfileSnapshot
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("day_tick")
data class DayTickEvent(
    val date: GameDate,
    val heroes: List<HeroSnapshot>,
    /** Display names for referenced partners outside the simulation roster. */
    val referencedHeroNames: Map<HeroId, String>? = null,
    /** Hero IDs explicitly confirmed deceased in the native world roster (`Death` status). */
    val deceasedHeroIds: Set<HeroId>? = null,
    /** Static scenario gentry/clan records (`GentryInfo.json`), keyed by native [ClanId]. */
    val scenarioClans: Map<ClanId, NativeClanSnapshot>? = null,
    /** Live runtime clan records (`COFAFGHCFPE`), keyed by native [ClanId]. */
    val liveClans: Map<ClanId, NativeClanSnapshot>? = null,
    /** Active player's personal household retainer roster (`FDJBDOAONLG`). */
    val playerHousehold: NativeHouseholdSnapshot? = null,
    /** Optional runtime identity proof and anchor family records for vanilla profile verification (`#68`). */
    val scenarioProfile: NativeScenarioProfileSnapshot? = null,
    /** Opaque Bridge capture identity. Absent on older peers, which cannot authorize a native repair. */
    val repairSnapshotId: String? = null,
    /** Verified native historical-to-runtime hero identity replacements (`FDJBDOAONLG.GNHKEFIMIMC`, M2 F1). */
    val heroIdentities: NativeHeroIdentitySnapshot? = null,
    /**
     * Raw hero IDs observed as native `Death` while `birthYear > gameYear` in this capture (M2 F2a, D23).
     *
     * - `null` (or omitted): unavailable coverage (including legacy Bridge peers); never clears prior D23 flags.
     * - `emptySet()`: confirmed capture with zero pre-birth deaths observed this tick; never clears prior D23 flags.
     * - Non-empty: must be disjoint from [deceasedHeroIds] and active [heroes].
     */
    val preBirthDeathHeroIds: Set<HeroId>? = null,
) : BridgeEvent {
    init {
        if (preBirthDeathHeroIds != null) {
            if (deceasedHeroIds != null) {
                val deceasedOverlap = deceasedHeroIds.intersect(preBirthDeathHeroIds)
                require(deceasedOverlap.isEmpty()) {
                    "deceasedHeroIds and preBirthDeathHeroIds must be disjoint: $deceasedOverlap"
                }
            }
            if (heroes.isNotEmpty() && preBirthDeathHeroIds.isNotEmpty()) {
                val activeIds = heroes.mapTo(HashSet(heroes.size)) { it.heroId }
                val activeOverlap = activeIds.intersect(preBirthDeathHeroIds)
                require(activeOverlap.isEmpty()) {
                    "heroes and preBirthDeathHeroIds must be disjoint: $activeOverlap"
                }
            }
        }
    }
}
