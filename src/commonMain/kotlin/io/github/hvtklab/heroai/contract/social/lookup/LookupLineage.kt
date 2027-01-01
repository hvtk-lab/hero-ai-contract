package io.github.hvtklab.heroai.contract.social.lookup

import kotlinx.serialization.Serializable

/** Confirmed descent lineage qualifier for extended kinship display; omitted when unspecified. */
@Serializable
enum class LookupLineage {
    PATERNAL,
    MATERNAL,
}
