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
