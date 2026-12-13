# Analysis of ccon-cpt-demo

## Summary

| | |
|---|---|
| Application | ccon-cpt-demo 1.0.0-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | complete |
| Profile | layered (determined) |
| Base package | `io.camunda.demo` |
| Types in scope | 15 |
| with a role from the proposal | 15 |
| with a role from the code | 0 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 1.00 | 1.00 | persistence entities (mandatory, fulfilled): 6 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 5 repositories |
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): 8 types in model.. with framework references<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |

Reason: Best score, at least 0.60 and 0.05 ahead of the next profile.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `application-services` | `services.. class` | APPLICATION_SERVICE | 0 | 4: CustomerDatabaseService, KnowledgeBaseService, OrderDatabaseService, ProductCatalogService | high | DEPENDENCY uses repositories; TYPE_KIND class |
| `ignored` | `dto.. record` | IGNORE | 0 | 10: AddressDto, CustomerDto, KnowledgeBaseEntryDto, OrderDto, OrderItemDto, OrderItemInputDto, OrderRequestDto, PaymentInfoDto, RobotDto, UpgradeDto | medium | NAME_SUFFIX Dto; TYPE_KIND record |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `io.camunda.demo.model.Customer` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (CustomerRepository) |
| `io.camunda.demo.model.KnowledgeBaseEntry` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (KnowledgeBaseRepository) |
| `io.camunda.demo.model.Order` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (OrderRepository) |
| `io.camunda.demo.model.OrderItem` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (Order) |
| `io.camunda.demo.model.Robot` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (RobotRepository) |
| `io.camunda.demo.model.Upgrade` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (UpgradeRepository) |
| `io.camunda.demo.repositories.CustomerRepository` | REPOSITORY | `aggregate: Customer` | high | SIGNATURE stores (Customer); NAME_SUFFIX Repository |
| `io.camunda.demo.repositories.KnowledgeBaseRepository` | REPOSITORY | `aggregate: KnowledgeBaseEntry` | high | SIGNATURE stores (KnowledgeBaseEntry); NAME_SUFFIX Repository |
| `io.camunda.demo.repositories.OrderRepository` | REPOSITORY | `aggregate: Order` | high | SIGNATURE stores (Order); NAME_SUFFIX Repository |
| `io.camunda.demo.repositories.RobotRepository` | REPOSITORY | `aggregate: Robot` | high | SIGNATURE stores (Robot); NAME_SUFFIX Repository |
| `io.camunda.demo.repositories.UpgradeRepository` | REPOSITORY | `aggregate: Upgrade` | high | SIGNATURE stores (Upgrade); NAME_SUFFIX Repository |

## Scope and adapters

- Scope: `model..`, `repositories..`, `services..`
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role: none

Findings of the self-check:
- WARNING DDDLENS-140 Step Analyse conversation of process Customer support agent has the work type io.camunda.agenticai:aiagent:1, but no code performs it.
- WARNING DDDLENS-140 Step Customer support agent of process Customer support agent has the work type io.camunda.agenticai:aiagent-job-worker:1, but no code performs it.
- WARNING DDDLENS-140 Step Inform user about escalation of process Customer support agent has the work type send-chat-message, but no code performs it.
- WARNING DDDLENS-140 Step Report error to user of process Customer support agent has the work type send-chat-message, but no code performs it.
- WARNING DDDLENS-140 Step Send agent reply of process Customer support agent has the work type send-chat-message, but no code performs it.
- WARNING DDDLENS-144 Process Customer support agent waits for message user-message, but no code sends it.
- INFO DDDLENS-145 Process Customer support agent declares error AGENT_ERROR, but no code throws it.
- INFO DDDLENS-148 Process Customer support agent reads variable city, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable conversation_outcome, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable conversation_summary, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable country, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable customerId, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable final_judge_agent, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable items, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable orderItems, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable paymentAmount, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable properties, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable quantity, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable recommendation, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable robotId, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable shipmentAddress, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable street, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable toolCall, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable type, which neither the code nor the model sets.
- INFO DDDLENS-148 Process Customer support agent reads variable upgradeId, which neither the code nor the model sets.

## Deviations

Agreement with the existing configuration: 100.0 % (15 of 15 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `CustomerDatabaseService`, `KnowledgeBaseService`, `OrderDatabaseService`, `ProductCatalogService` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/saig0/ccon-2026-cpt-demo @ `8ad8f15798ecc64bd695a17d9519ba548b9a18a0`
- 34 source file(s) compiled, 0 skipped, 0 type(s) not available
