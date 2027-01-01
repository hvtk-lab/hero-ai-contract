package io.github.hvtklab.heroai.contract.social.lookup

import io.github.hvtklab.heroai.contract.common.id.ClanId
import io.github.hvtklab.heroai.contract.social.model.FamilyEvidenceSource
import kotlinx.serialization.Serializable

/** One distinct, player-visible explanation fact between the selected officer and a partner. */
@Serializable
data class LookupFactDto(
    val category: LookupFactCategory,
    val code: LookupFactCode,
    val source: FamilyEvidenceSource? = null,
    val status: LookupFactStatus = LookupFactStatus.ACTIVE,
    val lineage: LookupLineage? = null,
    val siblingCertainty: LookupSiblingCertainty? = null,
    val clanId: ClanId? = null,
)
