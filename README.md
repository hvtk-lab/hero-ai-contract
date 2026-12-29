# hero-ai-contract

Playing Heroes Have Souls? [Open the player guide](https://hvtk-lab.github.io/game-companion/).

Kotlin Multiplatform gameplay contracts for the bridge, local server and companion dashboard. This checkout also hosts the suite's shared design and requirements.

[Suite documentation](docs/README.md) · [Start or resume in OpenSpec](openspec/README.md) · [Sibling Kotlin builds use `includeBuild("../hero-ai-contract")`. See [local checks](AGENTS.md#4-build-and-verification). A reviewed version tag triggers [publication](.github/workflows/publish.yml) of Kotlin modules to GitHub Packages and the attested `fixtures-<version>.zip` to GitHub Releases. See [version policy](https://github.com/hvtk-lab/.github/blob/main/VERSIONING.md).

Use `https://maven.pkg.github.com/hvtk-lab/hero-ai-contract` with package read
access for group `io.github.hvtklab.heroai` and artifact `contract`. The publishing workflow uses its job token.

Verify fixtures against the release tag and reviewed commit before extraction.

```powershell
gh attestation verify fixtures-1.2.3.zip --repo hvtk-lab/hero-ai-contract `
  --signer-workflow hvtk-lab/hero-ai-contract/.github/workflows/publish.yml `
  --source-ref refs/tags/v1.2.3 --source-digest $expectedCommit
```
