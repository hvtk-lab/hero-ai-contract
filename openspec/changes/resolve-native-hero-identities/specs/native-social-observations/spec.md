## ADDED Requirements

### Requirement: Capture verified native hero identity replacements

The Bridge MUST read the verified native historical-to-runtime hero identity dictionary (`FDJBDOAONLG.GNHKEFIMIMC`) read-only on the game thread alongside the DayTick roster and emit it as `DayTickEvent.heroIdentities`.

#### Scenario: Populated, empty, and unavailable identity reads stay distinct
- **WHEN** `FDJBDOAONLG.GNHKEFIMIMC` is readable and non-empty
- **THEN** `DayTickEvent.heroIdentities` carries `NativeHeroIdentitySnapshot(replacements)` mapping each historical `HeroId` key to its runtime `HeroId` value in stable key order
- **AND** when the dictionary is readable and empty after world readiness, `heroIdentities` carries an empty `replacements` map
- **AND** when the binding is unavailable or fails mid-read, `heroIdentities` is omitted (`null`) without erasing prior persisted aliases.
