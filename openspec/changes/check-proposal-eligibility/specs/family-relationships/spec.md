## ADDED Requirements

### Requirement: Shared family evidence provenance
The contract SHALL define a single canonical string enum `FamilyEvidenceSource` covering `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` so Server (`#68`) and Social Lookup (`#69`) share origin provenance without adding wire payload fields.

#### Scenario: Curated provenance preserved separately from native observations
- **WHEN** a derived kinship path uses a curated historical supplement edge
- **THEN** its step provenance carries `CURATED_HISTORICAL` while native `SCENARIO` and `LIVE` rows remain unmodified

### Requirement: Verified vanilla gating for curated ancestry
Curated historical genealogy (starting with `cao-v1` covering Cao Song, Cao Cao, Cao De, Cao Ren, and Cao Chun via two anonymous intermediaries) SHALL apply only to campaigns whose `scenarioKey` is in the 23 verified vanilla scenarios and whose observed native `SCENARIO` anchor records match the expected vanilla identities and links. Unknown, modified, or unverifiable campaigns SHALL fall back to native-only evidence without affecting any other campaign.

#### Scenario: Modified campaign reusing vanilla IDs falls back
- **WHEN** a campaign reports a vanilla `scenarioKey` but native `SCENARIO` anchor links for the Cao anchors contradict or fail verification
- **THEN** curated `cao-v1` ancestry stays disabled for that campaign while native evidence remains active

### Requirement: Anonymous intermediary boundaries
Anonymous intermediary nodes created for curated ancestry SHALL use opaque non-historical identifiers (such as `placeholder:*`), SHALL never be written to native game records or persistent evidence tables, and SHALL never appear as actors, command targets, roster entries, search results, or player-facing names.

#### Scenario: Anonymous ancestor connects cousins without leaking identity
- **WHEN** `cao-v1` establishes the four first-cousin pairs and two uncle–nephew pairs among Cao Song, Cao Cao, Cao De, Cao Ren, and Cao Chun
- **THEN** each pair triggers the `#66` relationship and proposal restriction in both directions while no placeholder ID or fabricated historical name appears in commands or notifications
