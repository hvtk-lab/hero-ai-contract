## ADDED Requirements

### Requirement: Biological kinship checks for proposals
Confession, marriage, and sworn-oath checks SHALL block any confirmed `#66` biological path in either direction while keeping each action's other rules. Shared surname, clan, roster, service role, or faction alone SHALL NOT block any action.

#### Scenario: Indirect cousin pair blocked without direct role
- **WHEN** two otherwise eligible heroes are connected only by a confirmed first-cousin path with no direct pair role
- **THEN** confession, marriage, and sworn-oath routes produce no prompt, automatic bond, notification, or journal entry

#### Scenario: Shared clan alone remains eligible
- **WHEN** two otherwise eligible heroes share a `#67` clan affiliation with no confirmed `#66` path and no pair-relevant disputed evidence
- **THEN** confession, marriage, and sworn oaths remain available under their existing rules

### Requirement: Defer on pair-relevant disputed ancestry
When no confirmed prohibited path exists for a pair, proposals SHALL defer only if a consistent selection of credible disputed evidence within 2 hops of either hero could establish a supported `#66` prohibited path between them. A confirmed prohibited path SHALL override any separate dispute. Missing parent records, impossible self-loops, or disputes on unrelated branches SHALL NOT block or defer the pair.

#### Scenario: Disputed shared grandparent defers
- **WHEN** two otherwise eligible heroes share a grandparent only through disputed parent claims that form a consistent cousin path
- **THEN** the proposal is deferred without issuing a bond, rejection, cooldown, or points change

#### Scenario: Confirmed path overrides separate dispute
- **WHEN** two heroes have a confirmed prohibited `#66` path and also a separate unrelated or competing disputed claim
- **THEN** the confirmed path blocks the proposal

### Requirement: Withdraw stale offers and recheck replies
When a confirmed block or pair-relevant conflict affects an open offer, the server SHALL withdraw it even between monthly ticks, resolving the choice and acking its command in one transaction without bond, rejection, cooldown, or points changes. Replies SHALL be rechecked against current batch evidence.

#### Scenario: Dispute arrives before acceptance in same batch
- **WHEN** a proposal is open from day 100 and day 101 delivers a pair-relevant disputed link followed by an acceptance for the same command ID
- **THEN** the offer is withdrawn without a bond, penalty, cooldown, or pending command, repeating the reply has no effect, and rewinding to day 100 restores the original open choice and command together

#### Scenario: Love-rival outcome guarded on prohibited suitor and crush
- **WHEN** a player responds to a pending love-rival choice after the suitor and crush have a confirmed or pair-relevant disputed prohibited path
- **THEN** no branch grants points, records success, or forms a suitor-crush bond

### Requirement: Reconcile legacy NPC kinship bonds without revoking player or spouse bonds
Normalization SHALL resolve single unambiguous native blood roles ahead of `SPOUSE`, `BELOVED`, `LOVER`, and `SWORN_BOND`. Legacy NPC-to-NPC non-spouse bonds contradicted by confirmed kinship SHALL be downgraded via `RevokeRelationCommand` while preserving affinity metrics and never revoking player or `SPOUSE` bonds.

#### Scenario: Extended kin NPC sworn bond downgraded to friendship tier
- **WHEN** two NPCs hold a `SWORN_BOND` in a legacy save and verified `cao-v1` confirms they are first cousins
- **THEN** the server ends the bond with `REVOKED_KINSHIP`, preserves metrics, caps stage at a friendship tier, and emits `RevokeRelationCommand` with positive directional `RelationLevel` values

#### Scenario: Player and spouse bonds remain untouched
- **WHEN** a pair involves the player or holds an active `SPOUSE` bond
- **THEN** kinship-bond reconciliation never emits `RevokeRelationCommand` for that pair
