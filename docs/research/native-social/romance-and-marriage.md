# Player Romance and Marriage Probe (2026-12-22)

Direct reads from the running Yuan Shao save after the accepted commands
drained. The existing native spouse `WJ10290` is the control.

| Direction | Hero stage | Partner dict entry | Spouse-list entry | Level entry |
|---|---|---|---|---|
| Yuan Shao → WJ10290 | None | 833 | Present | Absent |
| WJ10290 → Yuan Shao | Couple | 833 | Present | Absent |
| Yuan Shao → Wang Yi | None | Absent | Absent | Absent |
| Wang Yi → Yuan Shao | None | Absent | Absent | Absent |
| Yuan Shao → Qin Luofu | None | Absent | Absent | Absent |
| Qin Luofu → Yuan Shao | None | Absent | Absent | Absent |

Both apply commands had `acked=0` in SQLite, while the server's relationship
rows showed the accepted proposal labels independently of native state. The
native wedding group `10147705` ran in mission context `1000405`; its local
participant list was empty after the run.

## What the instrumented run proved

**Fact** — Both failures were target-selection failures, not writer
failures:

- Confession (event `1172008`) passed an empty NPC ID to the writer. The
  native handler uses selector mode 0, which reads the current dialogue NPC
  under ordinary interaction context — so binding the participant requires
  the ceremony/dialogue context to actually carry the intended NPC.
- Marriage resolved slot 0 to `WJ1017305`, and the native relationship
  writer received that ID for `1135808` and the later wedding writes.

Both intended pairs remained absent in both directions and both commands
still had `acked=0` after the ceremony closed. An observed writer call for
the expected NPC with no native change would have ruled out target
selection for that call; that is not what happened here.

## Design consequences

- A server-side "accepted" label is not evidence of native state. Until
  native confirmation exists (see
  [sworn-brotherhood.md](./sworn-brotherhood.md) open items), keep simulated
  outcomes and native observations separately labelled.
- Ceremony execution must verify the resolved participant **before**
  dispatching native writes, and verify the resulting storage afterwards.
  Bridge PRs #57/#62 (bind romance events to the accepted NPC; resolve the
  ceremony opening reply to the ceremony partner) address the binding side
  of this finding on `main`.

## Still `?`

- Whether NPC ↔ NPC confession/marriage ceremonies are supported by native
  at all, and through which entry points.
- Downgrade/remove-bond paths for romance — not investigated.
