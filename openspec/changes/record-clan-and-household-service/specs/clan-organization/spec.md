## ADDED Requirements

### Requirement: Directed clan and household observation wire
The Bridge SHALL report scenario clans, live clans (head and member set), and player personal household retainers (active and temporary borrowed retainers) as independently optional observations on `DayTickEvent`. Omitted or null values SHALL mean unavailable; empty maps or sets SHALL confirm absence only within their own scope and slot.

#### Scenario: Concurrent clan membership and borrowed retainer service
- **WHEN** Xiahou Yuan is borrowed from the Xiahou clan into Cao Cao's personal household for half a year
- **THEN** the tick preserves Xiahou Yuan in both `liveClans` and `playerHousehold` without erasing his Xiahou clan membership

#### Scenario: Distinct rosters with a shared surname
- **WHEN** Cao Cao's personal household lists four retainers and live clan `GI100715` lists Cao Song as head with sixteen members
- **THEN** both observations keep distinct scopes (`PLAYER_HOUSEHOLD` and `CLAN`) and neither merges into the other

#### Scenario: Legacy day tick without organization fields
- **WHEN** a legacy `DayTickEvent` omits `scenarioClans`, `liveClans`, and `playerHousehold`
- **THEN** it decodes cleanly with all three observations unavailable

### Requirement: Dated organization and retainer evidence history
The server SHALL retain normalized organization edges and per-slot coverage transitions (`PRESENT`, `EMPTY`, `UNAVAILABLE`) scoped by campaign, organization scope, organization ID, source, slot, hero, and observed game day. Only a complete read of the same scope and slot SHALL end omitted edges; unavailable reads SHALL leave prior edges active, duplicate deliveries SHALL be idempotent, and campaign rewind SHALL revert later observations and reopen intervals ended after the cutoff.

#### Scenario: Permanent admission with unavailable or updated clan read
- **WHEN** Zheng Hun is observed as head of `GI101415` on day 100 and enters Cao Cao's `playerHousehold` on day 110
- **THEN** his household retainer episode starts on day 110 without duplicating on replay, an unavailable read of `GI101415` preserves his earlier headship, and a complete `GI101415` read omitting him closes his live clan roles at day 110 without inferring expulsion or dissolution

#### Scenario: Complete roster bounds departure while failed read preserves evidence
- **WHEN** Xu Shu and Xun Yu are observed in `playerHousehold` on day 100, day 101 fails to read the retainer list (`null`), and day 102 reports a complete retainer list containing only Xu Shu
- **THEN** day 101 records `UNAVAILABLE` without ending either retainer, day 102 ends Xun Yu's service interval while keeping Xu Shu active, and rewinding to day 100 reopens Xun Yu's service independently of any other campaign
