## Context

The contract already owns the six capability specs and archived decisions. A store registration can reuse the same paths. The existing checker treats any OpenSpec config as proof that a feature map must exist locally.

## Goals / Non-Goals

Make plain commands resolve to the contract in each participating checkout. Keep machine paths private and leave unrelated projects alone.

## Decisions

Use the CLI-generated identity, the default shared checkout and the one-line store declaration. Publish the checker and contract identity before consumer adoption. Keep strict feature coverage checks on the host. The caller pins the checker independently of local registration so documentation CI needs no sibling clone.

## Risks / Trade-offs

The registered checkout follows its current Git branch. Check the resolved root and branch before editing. A local specs or changes directory can override routing. Reject duplicates in CI. Disconnect with `openspec store unregister hero-ai` so the checkout survives.
