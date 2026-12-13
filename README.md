# dddlens showcase

dddlens on real code: public DDD and hexagonal repositories from GitHub. The showcase
checks that dddlens recognises in them what their authors describe (aggregates, entities, interfaces, channels,
databases, bounded contexts) and keeps a gallery of the results.

It lives apart from dddlens, so that the build of dddlens stays short. It is started by hand when a change of dddlens
shows in these outputs: recognition, analysis or outputs that the public examples show. A
specification or pull request of dddlens says "Showcase: run (result)" or "Showcase: not needed (reason)".

## Requirements

- JDK 25, Maven 3.9, Git, network access to GitHub.
- dddlens: the POM names the version the showcase runs against (`dddlens.version`); in this repository it is a
  release from Maven Central, nothing to build. To try another version, for example the one under development, build
  [dddlens](https://github.com/frankkimm/dddlens) next to this repository (`../dddlens`), install it into the local
  Maven repository and name its version:

  ```bash
  cd ../dddlens && mvn install -DskipTests
  cd ../dddlens-showcase && mvn verify -Ddddlens.version=<version of ../dddlens>
  ```

  Without that installed version Maven stops with "Could not find artifact de.kimmlingen.dddlens:dddlens-bootstrap".

## Run

```bash
mvn verify                                        # all public examples
mvn verify -Dshowcase.only=cargotracker,library   # only these (names from public-examples/dddlens-workspace.yaml)
mvn verify -Dshowcase.updateGallery=true          # also update gallery/ and the proposed configurations (commit them)
```

The repositories are fetched once into `target/repositories` and reused. Results: `target/showcase/result.md` and
`target/showcase/index.html` (with dddlens version and commit), the outputs per application below
`target/showcase/<name>/`.

The section `deployments` of the workspace file names the Helm charts and Istio rules of habitcentric with their
environments; each of its applications is run with these deliveries, and the operations view of dddlens shows them.

`public-examples/dddlens-workspace.yaml` also opens in the web UI of dddlens: the configurations next to it are the
proposals of the last update. dddlens describing itself is part of the dddlens repository (`src/dddlens/`) and is
published there.

## Contents

| Path | Content |
|---|---|
| `public-examples/dddlens-workspace.yaml` | the public repositories with fixed commits |
| `public-examples/expectations.yaml` | what is expected per repository, taken from the code and documentation of each project; for repositories with Helm charts also the rendered resources per environment (`deployment`) |
| `public-examples/<name>/dddlens.yaml` | the configuration dddlens proposes for each repository, checked in so that the workspace opens in the web UI; the run compares a fresh proposal with it |
| `src/test/java/…/ShowcaseIT.java` | the run and its checks |
| `gallery/examples/` | diagrams and reports of the repositories with an open licence |
| `.github/workflows/pages.yml` | publishes `gallery/` as GitHub Pages whenever it changes |

## Licence

Apache License 2.0, like dddlens. The gallery contains outputs generated from the public repositories named there;
their licences are listed per repository.
