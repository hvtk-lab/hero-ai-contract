package io.github.hvtklab.heroai.contract.social.observation

import io.github.hvtklab.heroai.contract.common.id.HeroId
import kotlinx.serialization.Serializable

/**
 * Optional runtime identity proof for the loaded scenario catalogue and anchor hero family records
 * (including deceased/absent anchors outside the playable roster).
 *
 * Absent or null values mean unavailable; older or unverified clients fall back to native-only checks.
 */
@Serializable
data class NativeScenarioProfileSnapshot(
    val profileId: String? = null,
    val heroCatalogueSha256: String? = null,
    val storyHeroCatalogueSha256: String? = null,
    val gentryCatalogueSha256: String? = null,
    val anchorFamilies: Map<HeroId, NativeFamilySnapshot>? = null,
)
