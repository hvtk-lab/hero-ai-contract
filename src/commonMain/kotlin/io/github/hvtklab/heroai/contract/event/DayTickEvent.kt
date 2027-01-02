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
) : BridgeEvent
