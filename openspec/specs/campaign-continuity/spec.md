# campaign-continuity Specification

## Purpose

Define the existing server guarantees for campaign selection, synchronization and active history when a player restores a save.

## Requirements

### Requirement: Campaign isolation
The server SHALL scope active records and searches to the selected campaign. The identity SHALL account for player ID, scenario, player name, birth year and the optional branch when supplied.

#### Scenario: Same officer in two campaigns
- **WHEN** two sessions share a player ID but have different scenarios
- **THEN** searching one campaign excludes the other campaign's memories

#### Scenario: Distinct branches
- **WHEN** two otherwise identical campaign references supply distinct nonempty branch IDs
- **THEN** they resolve to different campaign keys

### Requirement: Replay and restore
The server SHALL treat a replay of the current session generation for the same campaign as idempotent. A valid new synchronization to an earlier day SHALL exclude later records from active history and retain the applicable earlier state.

#### Scenario: Delayed observation
- **WHEN** an event dated day 105 enters the journal on day 117 and the campaign rewinds to day 110
- **THEN** neither the active journal nor its full-text search returns that memory

#### Scenario: Pending work across a restore
- **WHEN** a command queued before the cutoff was applied afterward and a second command was queued after the cutoff
- **THEN** the earlier command reopens and the later command leaves the active queue

#### Scenario: Replayed session
- **WHEN** the active campaign and epoch are submitted again
- **THEN** the server returns the existing synchronization result without applying another rewind
