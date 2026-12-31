## ADDED Requirements

### Requirement: Shared family evidence provenance
The contract SHALL define a single canonical string enum `FamilyEvidenceSource` covering `SCENARIO`, `LIVE`, and `CURATED_HISTORICAL` so Server (`#68`) and Social Lookup (`#69`) share origin provenance without duplicating enum definitions.

#### Scenario: Curated provenance preserved separately from native observations
- **WHEN** a derived kinship path uses a curated historical supplement edge
- **THEN** its step provenance carries `CURATED_HISTORICAL` while native `SCENARIO` and `LIVE` rows remain unmodified

### Requirement: Independent runtime verification for curated ancestry
Curated `cao-v1` ancestry SHALL apply only when `DayTickEvent.scenarioProfile` independently satisfies all required loaded anchor links and roles, audited catalogue SHA-256 hashes, `profileId`, and a `scenarioKey` in the 23 vanilla scenarios. Stored DB rows SHALL detect contradictions only and SHALL NOT manufacture proof. Unverified runtime anchors SHALL NOT be stored as static `SCENARIO` evidence.

#### Scenario: Empty runtime anchors cannot verify from stored rows
- **WHEN** `scenarioProfile` carries matching hashes and five empty runtime anchor records while stored `SCENARIO` edges contain the expected Cao links
- **THEN** verification fails and curated `cao-v1` ancestry stays disabled

#### Scenario: Deceased anchors verify Guandu without entering playable roster
- **WHEN** Guandu (`S10102`) starts with Cao De and Cao Song in `Death` state outside `heroes` and supplies a matching verified `scenarioProfile` covering all five Cao anchors
- **THEN** curated `cao-v1` ancestry is enabled without adding deceased heroes to `heroes` or emitting placeholder IDs

### Requirement: Shared child evidence across all heroes
Shared-child checks for NPC romance/spouse repair SHALL inspect both parents' `CHILDREN` coverage and directed parent/child edges across all heroes (including deceased, off-roster, and generated heroes), distinguishing `PRESENT`, `ABSENT`, and `UNKNOWN`. Missing, incomplete, stale, or disputed evidence SHALL yield `UNKNOWN`.

#### Scenario: Deceased or off-roster shared child preserves bond
- **WHEN** two NPCs hold a `SPOUSE`, `LOVER`, or `BELOVED` bond and share a confirmed deceased or off-roster child
- **THEN** the bond, parent links, and history are preserved with no repair command

#### Scenario: Child by another partner alone does not block verified childless romance repair
- **WHEN** complete `CHILDREN` coverage confirms two NPC lovers have no shared child (even if one has a child with another partner)
- **THEN** shared-child status is `ABSENT` and non-spouse romance repair may proceed while preserving all parent links

#### Scenario: Incomplete child evidence defers repair
- **WHEN** either NPC's `CHILDREN` slot is unavailable, incomplete, stale, or disputed and no shared child is confirmed
- **THEN** shared-child status is `UNKNOWN` and destructive repair is deferred

### Requirement: Anonymous intermediary boundaries
Anonymous intermediary nodes created for curated ancestry SHALL use opaque non-historical identifiers (`placeholder:*`), SHALL never be written to native game records or persistent evidence tables, and SHALL never appear as actors, command targets, roster entries, search results, or player-facing names.

#### Scenario: Anonymous ancestor connects cousins without leaking identity
- **WHEN** `cao-v1` establishes the four first-cousin pairs and two uncle–nephew pairs among Cao Song, Cao Cao, Cao De, Cao Ren, and Cao Chun
- **THEN** each pair triggers the `#66` relationship and proposal restriction in both directions while no placeholder ID or fabricated historical name appears in commands, rosters, or notifications

#### Scenario: A reverse child entry cannot replace a father
- **WHEN** Cao Song lists Cao De as a child but Cao De reports no father or reports Cao Song only as mother
- **THEN** the verifier SHALL disable the curated supplement while leaving native evidence available
