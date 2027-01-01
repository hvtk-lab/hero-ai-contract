## Decisions

D1–D3 scope World Context to a transaction and its current evidence cutoff. A directed pair has an optional measured score and may qualify for Lookup through family, clan, household or a bond. The projection owns visibility and row eligibility. Working reconciliation state advances independently of the prepared family snapshot.

D4 preserves separate Reply, Battle and ACK entry points. In DayTick, record observations, reconcile bond lifecycle, sync native outgoing metrics, reconcile Crush, seed history, repair kinship, apply friendship caps, and withdraw choices. Simulation and monthly work follow withdrawal. Re-read lifecycle episodes after insertion when a later repair needs their SQLite IDs.

```mermaid
flowchart LR
    Record[Record observations and load context] --> Bonds[Reconcile lifecycle]
    Bonds --> Outgoing[Sync outgoing metrics] --> Crush[Reconcile Crush]
    Crush --> Seed[Seed history] --> Kinship[Repair kinship]
    Kinship --> Cap[Apply friendship cap] --> Choices[Withdraw choices]
    Choices --> Simulate[Run simulation] --> Commit[Commit batch]
    Commit --> Publish[Publish proof and audit]
```

D5 publishes or clears scenario proof only after a successful commit, with the writer still held. In a batch, select the latest eligible processed tick at the reply cutoff while preserving explicit clears. A replay of the active epoch leaves retained proof alone. A new epoch, campaign or rewind discards incompatible proof.

D6 isolates the entry-point rename. D7 and D9 gate native diagnostics at DEBUG and reserve mutation success audit for committed results. D8 removes redundant pending protection only after verifying equivalence and retaining first-sync semantics. D10 runs the ghost sworn-bond reproducer before deciding whether a fix is needed. R5 gives tests and production the same interpretation of current bond coverage.

The D10 reproducer found that merged Server `884fe24` ended the sworn episode while Lookup still displayed `BEST_FRIEND`. Commit `64b21ca` reapplies the observed hostile stance at severance when the baseline tier was recorded while the bond was protected. A pending relation or repair command continues to protect the pair. The bond-ended journal entry is the sole transition event.

## Read scopes

| Caller | Reads |
|---|---|
| DayTick | Record dated observations, then bulk-load current relationships, lifecycle, family and organization snapshots, outgoing baselines, commands, choices and Crush marks. Reload changed lifecycle rows for persisted episode IDs. |
| Reply | Load current relationships and lifecycle, pending repairs, and bond, family and organization evidence at the reply date. Consult the hero directory for off-roster romance partners whose death has not been observed in the live roster. |
| Lookup and Journal | Reuse the validated session to resolve campaign and date. Bulk-load the selected officer's relationships and lifecycle, directory and evidence, then read journal events and Crush marks. Pair projection performs no SQL. |
| Mark Crush | Use the confirmed active or unverified pair episode, cutoff native evidence and the same prepared family eligibility rule used by Journal and DayTick. |

## Boundary Case

A DayTick can insert a bond episode and then queue a kinship repair. The repair must reference the inserted SQLite ID. A later reply in the same batch sees changes already written by earlier stages. If a subsequent write fails, the episode, command and receipt roll back together and retained proof still describes the last committed batch.
