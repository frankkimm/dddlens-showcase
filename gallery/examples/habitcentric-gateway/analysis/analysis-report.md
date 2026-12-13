# Analysis of habitcentric-gateway

## Summary

| | |
|---|---|
| Application | habitcentric-gateway unspecified |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | hexagonal (determined) |
| Base package | `de.codecentric.hc.gateway` |
| Types in scope | 0 |
| with a role from the proposal | 0 |
| with a role from the code | 0 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): no domain package<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |
| layered | 0.00 | 0.00 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

none

## Single assignments

none

## Scope and adapters

- Scope: 
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages: none

## Partitioning

No bounded contexts proposed: fewer than two packages below the base package with layer packages of their own

## Open

Types without a role: none

Findings of the self-check:
- INFO DDDLENS-110 No type has a role; no diagram is rendered.

## Deviations

Agreement with the existing configuration: 100.0 % (0 of 0 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `technicalPackages` | 1 | `security..` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/codecentric/habitcentric @ `1695e6c1ec521019bf1d6e764cfc469a5260fdb0`
- 7 source file(s) compiled, 0 skipped, 4 type(s) not available

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AllArgsConstructor` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.SecurityConfig` |
| `Getter` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.GatewayAuthConfig` |
| `Setter` | `de.codecentric.hc.gateway.security.GatewayAuthConfig` |
| `lombok` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.GatewayAuthConfig`, `de.codecentric.hc.gateway.security.SecurityConfig` |

### Methods that could not be compiled (no calls)

- `de.codecentric.hc.gateway.security.ApplicationUser#<init>`
- `de.codecentric.hc.gateway.security.ApplicationUser.Role#<clinit>`
- `de.codecentric.hc.gateway.security.ApplicationUser.Username#<clinit>`
- `de.codecentric.hc.gateway.security.SecurityConfig#<init>`
- `de.codecentric.hc.gateway.security.SecurityConfig#commonConfig`
- `de.codecentric.hc.gateway.security.SecurityConfig#configureAuthorization`
- `de.codecentric.hc.gateway.security.SecurityConfig#passwordEncoder`
- `de.codecentric.hc.gateway.security.SecurityConfig#springSecurityFilterChain`
- `de.codecentric.hc.gateway.security.SecurityConfig#userAuthoritiesMapper`
- `de.codecentric.hc.gateway.security.SecurityConfig#userDetailsService`
