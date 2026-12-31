package io.github.hvtklab.heroai.contract.social.model

import kotlinx.serialization.Serializable

/** Canonical origin provenance for directed family evidence across Server and Social Lookup. */
@Serializable
enum class FamilyEvidenceSource {
    /** Native scenario catalogue observation (e.g., `Hero.json`). */
    SCENARIO,

    /** Native live runtime observation captured during campaign play. */
    LIVE,

    /** Reviewed curated historical supplement applied only to verified vanilla campaigns. */
    CURATED_HISTORICAL,
}
