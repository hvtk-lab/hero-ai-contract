## ADDED Requirements

### Requirement: Canonical social bond lifecycle
Server SHALL record directed `LIVE` bond observations in `bond_evidence_edges` / `bond_evidence_coverage` and reconcile at most one non-reverted `ACTIVE` episode per canonical pair in `social_bonds` (`ACTIVE`, `ENDED`, `UNVERIFIED`).

#### Scenario: Competing bond priority without false divorce
- **WHEN** complete evidence reports both `SPOUSE` and `SWORN_BOND` for the same canonical pair
- **THEN** only `SPOUSE` is `ACTIVE`, all directed observations remain stored, the conflict is logged, and no `DIVORCED` memory is recorded

#### Scenario: One-sided absence never ends an active bond
- **WHEN** owner A reports no bond toward B while B's relevant bond slot is `UNAVAILABLE`
- **THEN** the existing active bond remains intact and no synthetic reverse observation is written

#### Scenario: Unverified legacy bond lifecycle
- **WHEN** migration encounters a score-table bond label with no mutable history
- **THEN** it creates a `LEGACY` / `UNVERIFIED` episode that blocks conflicting mutations without claiming native confirmation, and rewind across later confirmation preserves the prior `UNVERIFIED` episode

#### Scenario: Historical journal token decoding
- **WHEN** an existing journal memory references a retired `SpecialRelationType` token
- **THEN** the journal renders it via an internal legacy decoder without reintroducing the retired wire enum

#### Scenario: Unclassified romance preserves prior subtype (D22)
- **WHEN** a pair holds an active `BELOVED` (or `LOVER`) bond and a capture reports the partner in `unclassifiedRomance`
- **THEN** Server keeps the prior subtype without downgrading to `LOVER`, ending the bond, or emitting a native rewrite command

#### Scenario: Simulation bond ends only after native confirmation (D23)
- **WHEN** an NPC–NPC `SIMULATION` bond has been ACKed without prior native confirmation and both directions report `EMPTY`
- **THEN** Server keeps the episode `ACTIVE`; once native confirms the exact bond subtype and records `native_confirmed_game_day`, subsequent bilateral confirmed absence ends it once while rewind before that day clears the confirmation and restores protection

#### Scenario: Freshness, downgrade, reply, and empty-roster protections (F2–F6)
- **WHEN** a subsequent tick has `bonds = null`, an absent roster owner, a partial slot read, a conflicting reply against an `UNVERIFIED` episode, or an empty-roster monthly decay tick
- **THEN** retained edges never resurrect a kinship-revoked bond, stale `EMPTY` never triggers `DIVORCED`, protected `ACTIVE`/`UNVERIFIED` episodes are never downgraded without confirmed absence, conflicting replies are deferred without mutating bonds or queueing commands, and monthly decay preserves protected bonds
