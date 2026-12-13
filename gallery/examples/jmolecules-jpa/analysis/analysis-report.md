# Analysis of jmolecules-jpa

## Summary

| | |
|---|---|
| Application | jmolecules-jpa 1.0.0-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | hexagonal (determined) |
| Base package | `org.jmolecules.examples.jpa` |
| Types in scope | 13 |
| with a role from the proposal | 0 |
| with a role from the code | 13 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal | 0.00 | 1.00 | framework-free domain (mandatory, not fulfilled): 13 types in customer.., order.. with framework references<br>aggregate (mandatory, fulfilled): 2 domain types with an identity held by no other<br>ports (mandatory, fulfilled): 2 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 1.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 2 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, not fulfilled): 2 domain types with an identity held by no other |
| layered | 0.00 | 1.00 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

none

## Single assignments

none

## Scope and adapters

- Scope: `customer..`, `order..`
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages: none

## Partitioning

No bounded contexts proposed: fewer than two packages below the base package with layer packages of their own

## Open

Types without a role: none

Findings of the self-check: none

## Deviations

Agreement with the existing configuration: 100.0 % (13 of 13 types).

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/xmolecules/jmolecules-examples @ `54035665cb14df6619c2a6dc9ef56a68889f7973`
- 8 source file(s) compiled, 0 skipped, 0 type(s) not available
- Lombok 1.18.34: generated members through its agent
