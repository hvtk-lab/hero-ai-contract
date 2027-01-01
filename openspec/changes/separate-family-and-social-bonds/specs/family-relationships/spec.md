## ADDED Requirements

### Requirement: Separation of legacy blood labels from bond storage
Server storage SHALL NOT persist blood kinship labels in `social_bonds` or `relationships`. Family kinship evidence SHALL come strictly from directed family evidence tables (and verified curated catalogues).

#### Scenario: Migration drops legacy blood labels without inventing edges
- **WHEN** a v12 database containing blood labels in `special_relations` or `relationships.special_role` is migrated to v13
- **THEN** those legacy blood labels are omitted from `social_bonds` and `relationships`, existing `family_evidence_edges` and `family_evidence_coverage` are preserved intact, and no synthetic family edges are created

#### Scenario: Progression stages do not fabricate kinship
- **WHEN** a relationship carries stage `BROTHER` or `SAME_BLOOD` with no directed family evidence
- **THEN** Server does NOT create sibling or parent/child family facts
