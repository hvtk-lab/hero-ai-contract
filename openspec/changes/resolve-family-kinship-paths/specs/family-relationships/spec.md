## ADDED Requirements

### Requirement: Cutoff kinship recomputation
The server SHALL recompute supported family paths and quarantined claims from non-reverted evidence active at the requested campaign cutoff day (`observed_day <= day` and `ended_day IS NULL OR ended_day > day`). Observation dates SHALL remain distinct from unknown effective dates (`effectiveDay = null` when not supplied). Earlier cutoff queries SHALL reveal nothing about later observations or withdrawals.

#### Scenario: Dispute, failed read, withdrawal, and rewind
- **WHEN** day 100 scenario evidence names father A for Liu Feng, day 110 live evidence names father B, day 115 fails to read the live father slot, and day 120 reports a complete empty live father slot
- **THEN** day 100 supports A with no quarantine, day 110 quarantines both A and B, day 115 preserves the quarantine, day 120 supports A again, and querying or rewinding to day 110 restores the dispute

#### Scenario: Unknown effective dates stay unknown
- **WHEN** a family edge is observed on day 100 without a supplied effective date
- **THEN** the supporting evidence retains `observedDay = 100` and `effectiveDay = null` without treating day 100 as the start or end of parentage

### Requirement: Multi-generation descent path resolution
The server SHALL derive parent, child, sibling, grandparent, grandchild, aunt/uncle, niece/nephew, and first-cousin paths in both directions from supported directed evidence, including paths through deceased intermediaries. Each distinct lineage path SHALL preserve its supporting sources, directions, roles, and observation dates. Unspecified parental roles from reverse `CHILD` edges SHALL remain unresolved, and explicit sibling reports SHALL remain usable when parents are unknown.

#### Scenario: Shared deceased father with unknown, matching, or distinct mothers
- **WHEN** Cao Pi and Cao Zhi both name deceased Cao Cao as father without a direct sibling record
- **THEN** the paternal sibling path survives with full-versus-half unresolved while mothers are unknown, becomes full when both share the same maternal ID, and becomes half when they have distinct established maternal IDs

#### Scenario: Dual first-cousin paths and maternal control
- **WHEN** Sun Ce and Sun Quan share Sun Jian and Lady Wu, and Sun Ce's daughter and Sun Deng are linked to their fathers
- **THEN** resolving Sun Ce's daughter and Sun Deng returns both first-cousin paths, aunt/uncle and niece/nephew paths hold in both directions, and a maternal-only control resolves along the maternal line

#### Scenario: Reverse child edge without specified parental role
- **WHEN** only a `CHILD` edge exists from parent to child with no `FATHER` or `MOTHER` edge
- **THEN** the parent and child paths resolve in both directions with parental role left unspecified

### Requirement: Conflict and cycle quarantine
The server SHALL quarantine conflicting or impossible family claims regardless of input order while keeping unrelated clean paths intact. Quarantined conditions SHALL include more than one distinct father, more than one distinct mother, the same hero listed as both father and mother, more than two distinct total parents (including reverse `CHILD` edges), self-parentage, and parent-child cycles.

#### Scenario: Conflicting fathers do not break a clean maternal line
- **WHEN** a child has two distinct fathers and one clean mother
- **THEN** both father claims are quarantined regardless of input order while the clean maternal path survives

#### Scenario: Parent-child cycle quarantined symmetrically
- **WHEN** three parent-child edges form a cycle (`A -> B -> C -> A`)
- **THEN** all three cycle edges are quarantined regardless of input order and none appear in supported paths

### Requirement: Separation of descent from non-descent ties
The server SHALL compute descent paths exclusively from family evidence edges. Adoption, marriage, sworn oaths, clan recognition, and shared surnames alone SHALL NOT establish a biological family path.

#### Scenario: Adoption and shared surname supply no descent path
- **WHEN** Liu Feng has an adoptive or sworn `special_relations` link to Liu Bei and two unrelated heroes share a surname with no family evidence edges
- **THEN** neither creates a supported biological kinship path
