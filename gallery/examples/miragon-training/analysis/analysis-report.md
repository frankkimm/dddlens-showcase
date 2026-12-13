# Analysis of miragon-training

## Summary

| | |
|---|---|
| Application | miragon-training 1.0-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | complete |
| Profile | hexagonal (determined) |
| Base package | `io.miragon.example` |
| Types in scope | 40 |
| with a role from the proposal | 40 |
| with a role from the code | 0 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal | 1.00 | 1.00 | framework-free domain (mandatory, fulfilled): 10 types in domain.. without framework references<br>aggregate (mandatory, fulfilled): 2 domain types with an identity held by no other<br>ports (mandatory, fulfilled): 17 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 1.00 | ports in both directions (mandatory, fulfilled): 13 inbound and 4 outbound ports<br>adapters (mandatory, fulfilled): 103 types in the adapter packages<br>no aggregate (mandatory, not fulfilled): 2 domain types with an identity held by no other |
| layered | 0.00 | 0.12 | persistence entities (mandatory, fulfilled): 2 types with a persistence annotation<br>no own domain layer (mandatory, not fulfilled): a framework-free domain package exists<br>repositories (mandatory, fulfilled): 2 repositories |

Reason: Best score, at least 0.60 and 0.05 ahead of the next profile.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `identities` | `domain.. record *Id` | IDENTITY | 10 | 4: NewsletterId, SubscriptionId, BikeId, BikeSubscriptionId | medium | NAME_SUFFIX Id; TYPE_KIND record |
| `values` | `domain.. record` | VALUE_OBJECT | 0 | 8: Email, Name, NewsletterId, NewsletterSubscription, SubscriptionId, BikeId, BikeSubscription, BikeSubscriptionId | medium | TYPE_KIND record; PACKAGE domain.. |
| `commands` | `application.port.inbound.. record` | DOMAIN_COMMAND | 0 | 2: StartBikeSubscriptionUseCase.Command, SubscribeToNewsletterUseCase.Command | high | SIGNATURE parameter of a use case; NAME_SUFFIX Command |
| `use-cases` | `application.port.inbound.. interface` | APPLICATION_SERVICE | 0 | 13: CheckBikeAvailabilityUseCase, NotifyBikeCancelationUseCase, SendBikeConfirmationMailUseCase, SendBikeWelcomeMailUseCase, SendPaymentReminderUseCase, SendRejectionMailUseCase, ShipBikeUseCase, StartBikeSubscriptionUseCase, AbortSubscriptionUseCase, ConfirmSubscriptionUseCase, SendConfirmationMailUseCase, SendWelcomeMailUseCase, SubscribeToNewsletterUseCase | high | SIGNATURE single method; NAME_SUFFIX UseCase; TYPE_KIND interface |
| `outbound-ports` | `application.port.outbound.. interface *Process` | OUTBOUND_SERVICE | 0 | 2: BikeSubscriptionProcess, NewsletterSubscriptionProcess | high | SUPERTYPE implemented by an adapter; TYPE_KIND interface |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `io.miragon.example.application.port.outbound.bike.BikeSubscriptionRepository` | REPOSITORY | `aggregate: BikeSubscription` | high | SIGNATURE loads and saves (BikeSubscription); TYPE_KIND interface; PACKAGE application.port.outbound.bike.. |
| `io.miragon.example.application.port.outbound.newsletter.NewsletterSubscriptionRepository` | REPOSITORY | `aggregate: NewsletterSubscription` | high | SIGNATURE loads and saves (NewsletterSubscription); TYPE_KIND interface; PACKAGE application.port.outbound.newsletter.. |
| `io.miragon.example.domain.NewsletterSubscription` | AGGREGATE_ROOT | `identity: id` | high | SIGNATURE loaded and saved (NewsletterSubscriptionRepository); DEPENDENCY identity field (id); PACKAGE domain.. |
| `io.miragon.example.domain.bike.BikeSubscription` | AGGREGATE_ROOT | `identity: id` | high | SIGNATURE loaded and saved (BikeSubscriptionRepository); DEPENDENCY identity field (id); PACKAGE domain.bike.. |

## Scope and adapters

- Scope: `application..`, `domain..`
- Roles inherited by implementations: yes
- Adapter section: `in.package: adapter.inbound..`, `out.package: adapter.outbound..`, `out.portPackage: application.port.outbound..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role: none

Findings of the self-check:
- WARNING DDDLENS-144 Process Bike Subscription Signup waits for message Message_BikeReceived, but no code sends it.
- WARNING DDDLENS-144 Process Bike Subscription Signup waits for message Message_PaymentReceived, but no code sends it.
- WARNING DDDLENS-144 Process Bike Subscription Signup waits for message Message_RequestCanceled, but no code sends it.
- WARNING DDDLENS-144 Process newsletter-subscription waits for message Message_SubscriptionConfirmed, but no code sends it.
- INFO DDDLENS-148 Process Bike Subscription Signup reads variable bikeAvailable, which neither the code nor the model sets.

## Deviations

Agreement with the existing configuration: 100.0 % (40 of 40 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `technicalPackages` | 1 | `adapter.process.config..` |
| `adapterGroups` | 2 | `BikeSubscriptionPersistenceAdapter → BikeSubscription`, `NewsletterSubscriptionPersistenceAdapter → NewsletterSubscription` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/miragon-trainings/c8-developer-training-exercises @ `ea8fc7c042d51490091cc29178224143845bf498`
- 74 source file(s) compiled, 0 skipped, 0 type(s) not available
