## ADDED Requirements

### Requirement: Shared family evidence provenance
The contract SHALL define a single canonical string enum `FamilyEvidenceSource` covering `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` so Server (`#68`) and Social Lookup (`#69`) share origin provenance without adding wire payload fields.

#### Scenario: Curated provenance preserved separately from native observations
- **WHEN** a derived kinship path uses a curated historical supplement edge
- **THEN** its step provenance carries `CURATED_HISTORICAL` while native `SCENARIO` and `LIVE` rows remain unmodified

### Requirement: Verified vanilla gating for curated ancestry
Curated `cao-v1` ancestry SHALL apply only when `DayTickEvent.scenarioProfile` carries a verified profile ID, matching audited catalogue SHA-256 hashes, a `scenarioKey` in the 23 vanilla scenarios, and matching loaded anchor records (including deceased anchors outside `heroes`). Unverified, modified, or legacy campaigns SHALL fall back to native-only evidence.

#### Scenario: Deceased anchors still verify vanilla Guandu
- **WHEN** Guandu (`S10102`) starts with Cao De and Cao Song in `Death` state outside `heroes` and supplies a matching `scenarioProfile` covering all five Cao anchors
- **THEN** curated `cao-v1` ancestry is enabled without adding deceased heroes to the playable roster

#### Scenario: Modified campaign reusing vanilla IDs falls back
- **WHEN** a campaign reports a vanilla `scenarioKey` but catalogue hashes or loaded Cao anchor records contradict or are missing
- **THEN** curated `cao-v1` ancestry stays disabled for that campaign while native evidence remains active

### Requirement: Anonymous intermediary boundaries
Anonymous intermediary nodes created for curated ancestry SHALL use opaque non-historical identifiers (such as `placeholder:*`), SHALL never be written to native game records or persistent evidence tables, and SHALL never appear as actors, command targets, roster entries, search results, or player-facing names.

#### Scenario: Anonymous ancestor connects cousins without leaking identity
- **WHEN** `cao-v1` establishes the four first-cousin pairs and two uncle–nephew pairs among Cao Song, Cao Cao, Cao De, Cao Ren, and Cao Chun
- **THEN** each pair triggers the `#66` relationship and proposal restriction in both directions while no placeholder ID or fabricated historical name appears in commands or notifications
