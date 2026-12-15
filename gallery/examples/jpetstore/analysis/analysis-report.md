# Analysis of jpetstore

## Summary

| | |
|---|---|
| Application | jpetstore 6.4.1-SNAPSHOT |
| dddlens | 0.4.0 |
| Status | partial |
| Profile | hexagonal-application (determined) |
| Base package | `org.mybatis.jpetstore` |
| Types in scope | 16 |
| with a role from the proposal | 7 |
| with a role from the code | 0 |
| without a role (open) | 9 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal-application | 0.04 | 0.11 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |
| hexagonal | 0.00 | 0.11 | framework-free domain (mandatory, fulfilled): 9 types in domain.. without framework references<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| layered | 0.00 | 0.00 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, not fulfilled): a framework-free domain package exists<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `primary-adapters` | `web.controllers.. class *Controller` | PRIMARY_ADAPTER | 0 | 5: AccountController, CartController, CatalogController, OrderController, RootController | high | ANNOTATION inbound annotation outside the adapter packages; PACKAGE web.controllers.. |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `org.mybatis.jpetstore.domain.Cart` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE domain.. |

## Scope and adapters

- Scope: `domain..`, `web..`
- Roles inherited by implementations: no
- Adapter section: `in.package: web.controllers..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role:
- `org.mybatis.jpetstore.domain.Account`
- `org.mybatis.jpetstore.domain.CartItem`
- `org.mybatis.jpetstore.domain.Category`
- `org.mybatis.jpetstore.domain.Item`
- `org.mybatis.jpetstore.domain.LineItem`
- `org.mybatis.jpetstore.domain.Order`
- `org.mybatis.jpetstore.domain.Product`
- `org.mybatis.jpetstore.domain.Sequence`
- `org.mybatis.jpetstore.web.configuration.StaxFactoryInitializationListener`

Findings of the self-check:
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Account has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.CartItem has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Category has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Item has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.LineItem has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Order has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Product has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.domain.Sequence has no role.
- WARNING DDDLENS-103 org.mybatis.jpetstore.web.configuration.StaxFactoryInitializationListener has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (16 of 16 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 6 | `AccountController`, `Cart`, `CartController`, `CatalogController`, `OrderController` |
| `technicalPackages` | 1 | `mapper..` |
| `nestedTypes` | 1 | `AccountController.AccountSession` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/mybatis/jpetstore-6 @ `c3dbf6f56f6bb0730478b0f38e16ec6dfd204b23`
- 25 source file(s) compiled, 0 skipped, 0 type(s) not available
