# Design: Scope Lookup to Present and Deceased Heroes (D9–D15)

## Decisions

- **D9:** Remove `Not in play` from Lookup rows, filters, counts, pages, icons, legend, Details status tags, and guide copy. Only `You` and `Deceased` (`†`) status indicators remain.
- **D10:** Separate campaign lifecycle state (`ALIVE` / `DECEASED` / `UNKNOWN`), Lookup visibility (`ACTIVE` or `DECEASED` only), and per-action gameplay eligibility.
- **D11:** Keep `UNKNOWN` (`NOT_IN_PLAY` / absent) nodes and raw evidence inside `PreparedFamilyEvidence.graph` so shared ancestors, shared-child protection, proposal eligibility, Crush, and rewind remain exact without leaking hidden ancestor names or IDs.
- **D12:** Present children captured by native `heroes` (`ACTIVE`) appear as living heroes in Lookup without granting simulation or proposal eligibility beyond existing rules.
- **D13–D15:** Keep Protocol v3 and Room v14 compatible. Preserve `LookupPartnerStatus.NOT_IN_PLAY` in the wire enum and internal `hero_directory`, never emit it in new Lookup rows, and defensively filter legacy `NOT_IN_PLAY` rows in `LookupDetailFormatter.VisibleConnections`. Supersedes the earlier R3 API expectation of emitting a `NOT_IN_PLAY` row for absent runtime heroes (internal directory stays `NOT_IN_PLAY`; Lookup hides the row until confirmed `ACTIVE` or `DECEASED`).
