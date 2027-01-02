# Proposal: Scope Lookup to Present and Deceased Heroes (D9–D15)

## Problem

In Guandu (year 200), opening Sun Quan (`WJ10020`) in Social Lookup exposed unborn/catalogue-only descendants (`WJ10482` Sun He, `WJ10250` Sun Hao, `WJ10494` Sun Liang) as `NOT_IN_PLAY` rows because `SocialLookupProjector` projected off-roster family graph candidates directly into Lookup and `SocialWindow` rendered an `Inactive / Not in play` icon whenever a row was `NOT_IN_PLAY` or non-jumpable.

## Change

- **D9–D11, D15:** Keep `UNKNOWN` / `NOT_IN_PLAY` heroes and raw evidence inside the internal family graph for kinship paths, shared-child protection, proposal eligibility, Crush blocking, and rewind, while scoping Lookup visibility (rows, counts, filters, pagination, Details, direct `journal(heroId)` queries) strictly to confirmed `ACTIVE` (present, including children like Cao Chong `WJ7`) and `DECEASED` heroes.
- **D12–D14:** Keep Protocol v3 and Room v14 unchanged (`LookupPartnerStatus.NOT_IN_PLAY` stays on the wire enum for compatibility but is never emitted in new Lookup rows). Remove `Not in play` legend/icon/locale keys from Bridge UI and Companion guide, and add defensive client-side filtering of legacy `NOT_IN_PLAY` rows.
