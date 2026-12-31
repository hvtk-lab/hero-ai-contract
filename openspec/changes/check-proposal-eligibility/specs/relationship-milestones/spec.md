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

### Requirement: Withdraw stale offers and recheck replies with scoped proof
When a confirmed block or pair-relevant conflict affects an open offer, the server SHALL withdraw it even between monthly ticks, resolving the choice and acking its command in one transaction without bond, rejection, cooldown, or points changes. Standalone replies SHALL use verified proof retained for the same campaign, session, and `gameDay <= replyDay` (invalidated on rewind/switch), never using a future tick.

#### Scenario: Dispute arrives before acceptance in same batch or split batch
- **WHEN** a proposal is open from day 100 and day 101 delivers a pair-relevant disputed link followed by an acceptance for the same command ID
- **THEN** the offer is withdrawn without a bond, penalty, cooldown, or pending command, repeating the reply has no effect, and rewinding to day 100 restores the original open choice and command together

#### Scenario: Session switch or rewind invalidates retained proof
- **WHEN** a campaign rewinds or switches sessions between a verified tick and a standalone reply
- **THEN** no proof crosses scopes and unverified campaigns fall back to native checks

#### Scenario: Love-rival outcome guarded on prohibited suitor and crush
- **WHEN** a player responds to a pending love-rival choice after the suitor and crush have a confirmed or pair-relevant disputed prohibited path
- **THEN** no branch grants points, records success, or forms a suitor-crush bond

### Requirement: Safe NPC kinship reconciliation and completion proof
The server SHALL leave player bonds, non-kin bonds, and disputed/clan-only bonds untouched. For incompatible NPC-to-NPC bonds under confirmed kinship, `SWORN_BOND` SHALL end once with `REVOKED_KINSHIP` (never `DIVORCED`); `SPOUSE`, `LOVER`, and `BELOVED` SHALL be preserved if a shared child exists, deferred if shared-child status is unknown, and repaired only when childlessness is verified (with `SPOUSE` separation disabled until natively verified).

#### Scenario: First-tick import with sworn kin produces one repair without divorce
- **WHEN** two sworn NPCs share a confirmed father with no direct label and are imported, seeded, ticked twice, acked, and followed by a clean snapshot
- **THEN** both rows end as `REVOKED_KINSHIP`, both stages are `SAME_BLOOD`, no `DIVORCED` entry appears, and no second command is queued

#### Scenario: Direct kinship restored per direction while extended kinship caps at BEST_FRIEND
- **WHEN** a graph-only father-child pair at 750 points and an extended cousin pair at 1,500/750 points are repaired
- **THEN** the direct pair restores `FATHER`/`MOTHER` and `CHILD` with `SAME_BLOOD` and null levels, while the extended pair preserves both totals and shows `BEST_FRIEND`/`GOOD_FRIEND` consistently across simulation, lookup, and Bridge

#### Scenario: Unrelated control retains BONDED while repaired pair caps at BEST_FRIEND
- **WHEN** an unrelated pair and a repaired extended-kin pair both hold 1,500 points
- **THEN** the unrelated control can display `BONDED` while the repaired extended-kin pair caps at `BEST_FRIEND`

#### Scenario: Bridge guards mutation and reports explicit repair outcome
- **WHEN** a queued repair encounters a switched player, active spouse, shared child, one-sided failure, or duplicate delivery
- **THEN** Bridge stops before writing levels on protected pairs, verifies both directions before reporting `APPLIED`/`ALREADY_APPLIED`, and returns `SUPERSEDED`/`SKIPPED_PROTECTED`/`INCOMPLETE` without false completion

#### Scenario: Stale local rows repaired without native command
- **WHEN** complete native observations confirm an invalid bond is already absent while Server rows remain active
- **THEN** Server closes the stale rows with `REVOKED_KINSHIP` without emitting a native command; unavailable observations alone never end a bond

#### Scenario: A refused removal cannot change history
- **WHEN** an oath removal receives missing, mismatched or incomplete proof
- **THEN** the Server SHALL keep the repair pending without ending either row. A protected or superseded result SHALL retire that request without applying it.

#### Scenario: Protected romance coexists with an oath
- **WHEN** NPC relatives with a shared child have both an oath and a romance
- **THEN** only the oath may end and the romance, child links and relationship levels SHALL survive

#### Scenario: First proof of kinship coincides with native disappearance
- **WHEN** a complete snapshot first shows a common father and the previous oath is gone in both directions
- **THEN** the Server SHALL close those rows locally without divorce history. One missing direction SHALL defer closure.

#### Scenario: An obsolete delivery encounters newer levels
- **WHEN** the original bond is absent and newer levels differ from a stale command
- **THEN** Bridge SHALL preserve them unless the current operation has proven partial progress

#### Scenario: Lookup checks the same clan evidence as ingestion
- **WHEN** scenario clan membership or explicit empty coverage contradicts Cao anchors at the lookup cutoff
- **THEN** Social Lookup SHALL reject curated ancestry for that campaign and evaluate the friendship cap using native kinship alone
