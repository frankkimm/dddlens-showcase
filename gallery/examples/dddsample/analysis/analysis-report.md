# Analysis of dddsample

## Summary

| | |
|---|---|
| Application | dddsample 2.0-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | complete |
| Profile | layered (determined) |
| Base package | `se.citerus.dddsample` |
| Types in scope | 39 |
| with a role from the proposal | 33 |
| with a role from the code | 0 |
| without a role (open) | 6 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.64 | 0.64 | persistence entities (mandatory, fulfilled): 6 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 8 repositories |
| hexagonal | 0.00 | 0.88 | framework-free domain (mandatory, not fulfilled): 31 types in domain.. with framework references<br>aggregate (mandatory, fulfilled): 3 domain types with an identity held by no other<br>ports (mandatory, fulfilled): 4 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.86 | ports in both directions (mandatory, not fulfilled): 0 inbound and 4 outbound ports<br>adapters (mandatory, fulfilled): 13 types in the adapter packages<br>no aggregate (mandatory, not fulfilled): 3 domain types with an identity held by no other |

Reason: Best score, at least 0.60 and 0.05 ahead of the next profile.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `domain-services` | `domain.model.. class *Factory` | DOMAIN_SERVICE | 0 | 2: CargoFactory, HandlingEventFactory | high | NAME_SUFFIX Factory; TYPE_KIND class |
| `values` | `domain.model.. class extends ValueObject` | VALUE_OBJECT | 0 | 11: Delivery, HandlingActivity, Itinerary, Leg, RouteSpecification, TrackingId, HandlingHistory, UnLocode, CarrierMovement, Schedule, VoyageNumber | high | SUPERTYPE own marker (ValueObject) |
| `use-cases` | `application.. interface *Service` | APPLICATION_SERVICE | 0 | 3: BookingService, CargoInspectionService, HandlingEventService | high | TYPE_KIND interface |
| `application-services` | `application.impl.. class` | APPLICATION_SERVICE | 0 | 3: BookingServiceImpl, CargoInspectionServiceImpl, HandlingEventServiceImpl | high | DEPENDENCY uses repositories; TYPE_KIND class |
| `primary-adapters` | `interfaces.. class *Controller` | PRIMARY_ADAPTER | 0 | 2: CargoAdminController, CargoTrackingController | high | ANNOTATION inbound interface; TYPE_KIND class |
| `ignored` | `interfaces.. class *DTO` | IGNORE | 0 | 6: CargoRoutingDTO, LegDTO, LocationDTO, RouteCandidateDTO, CargoTrackingDTO, HandlingEventDTO | medium | NAME_SUFFIX DTO; TYPE_KIND class |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `se.citerus.dddsample.domain.model.cargo.Cargo` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (DomainEntity); SIGNATURE stored by (CargoRepository) |
| `se.citerus.dddsample.domain.model.cargo.CargoRepository` | REPOSITORY | `aggregate: Cargo` | high | SIGNATURE stores (Cargo); NAME_SUFFIX Repository |
| `se.citerus.dddsample.domain.model.cargo.Leg` | ENTITY | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (ValueObject); DEPENDENCY owned (Cargo) |
| `se.citerus.dddsample.domain.model.handling.HandlingEvent` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (DomainEvent); SIGNATURE stored by (HandlingEventRepository) |
| `se.citerus.dddsample.domain.model.handling.HandlingEventRepository` | REPOSITORY | `aggregate: HandlingEvent` | high | SIGNATURE stores (HandlingEvent); NAME_SUFFIX Repository |
| `se.citerus.dddsample.domain.model.location.Location` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (DomainEntity); SIGNATURE stored by (LocationRepository) |
| `se.citerus.dddsample.domain.model.location.LocationRepository` | REPOSITORY | `aggregate: Location` | high | SIGNATURE stores (Location); NAME_SUFFIX Repository |
| `se.citerus.dddsample.domain.model.voyage.CarrierMovement` | ENTITY | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (ValueObject); DEPENDENCY owned (Voyage) |
| `se.citerus.dddsample.domain.model.voyage.Voyage` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SUPERTYPE own marker (DomainEntity); SIGNATURE stored by (VoyageRepository) |
| `se.citerus.dddsample.domain.model.voyage.VoyageRepository` | REPOSITORY | `aggregate: Voyage` | high | SIGNATURE stores (Voyage); NAME_SUFFIX Repository |
| `se.citerus.dddsample.domain.service.RoutingService` | APPLICATION_SERVICE |  | high | SIGNATURE implemented by (ExternalRoutingService); TYPE_KIND interface |
| `se.citerus.dddsample.domain.shared.DomainEntity` | IGNORE |  | medium | NAME_SUFFIX DDD marker; TYPE_KIND interface |
| `se.citerus.dddsample.domain.shared.DomainEvent` | IGNORE |  | medium | NAME_SUFFIX DDD marker; TYPE_KIND interface |
| `se.citerus.dddsample.domain.shared.ValueObject` | IGNORE |  | medium | NAME_SUFFIX DDD marker; TYPE_KIND interface |
| `se.citerus.dddsample.infrastructure.persistence.jpa.CargoRepositoryJPA` | REPOSITORY | `aggregate: Cargo` | high | SIGNATURE stores (Cargo); NAME_SUFFIX Repository |
| `se.citerus.dddsample.infrastructure.persistence.jpa.HandlingEventRepositoryJPA` | REPOSITORY | `aggregate: HandlingEvent` | high | SIGNATURE stores (HandlingEvent); NAME_SUFFIX Repository |
| `se.citerus.dddsample.infrastructure.persistence.jpa.LocationRepositoryJPA` | REPOSITORY | `aggregate: Location` | high | SIGNATURE stores (Location); NAME_SUFFIX Repository |
| `se.citerus.dddsample.infrastructure.persistence.jpa.VoyageRepositoryJPA` | REPOSITORY | `aggregate: Voyage` | high | SIGNATURE stores (Voyage); NAME_SUFFIX Repository |
| `se.citerus.dddsample.infrastructure.routing.ExternalRoutingService` | APPLICATION_SERVICE |  | high | DEPENDENCY uses repositories; TYPE_KIND class |
| `se.citerus.dddsample.interfaces.handling.ws.HandlingReportServiceImpl` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound interface; TYPE_KIND class |
| `se.citerus.dddsample.interfaces.tracking.ws.CargoTrackingRestService` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound interface; TYPE_KIND class |

## Scope and adapters

- Scope: `application..`, `domain..`, `infrastructure..`
- Roles inherited by implementations: no
- Adapter section: `in.package: interfaces..`
- Ignored packages:

| Pattern | Types | Confidence | Reason |
|---|---|---|---|
| `infrastructure.messaging.jms..` | 5 | low (uncertain) | no type with a role |
| `infrastructure.sampledata..` | 3 | low (uncertain) | no type with a role |

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role:
- `se.citerus.dddsample.application.ApplicationEvents`
- `se.citerus.dddsample.domain.shared.AbstractSpecification`
- `se.citerus.dddsample.domain.shared.AndSpecification`
- `se.citerus.dddsample.domain.shared.NotSpecification`
- `se.citerus.dddsample.domain.shared.OrSpecification`
- `se.citerus.dddsample.domain.shared.Specification`

Findings of the self-check:
- WARNING DDDLENS-103 se.citerus.dddsample.application.ApplicationEvents has no role.
- WARNING DDDLENS-103 se.citerus.dddsample.domain.shared.AbstractSpecification has no role.
- WARNING DDDLENS-103 se.citerus.dddsample.domain.shared.AndSpecification has no role.
- WARNING DDDLENS-103 se.citerus.dddsample.domain.shared.NotSpecification has no role.
- WARNING DDDLENS-103 se.citerus.dddsample.domain.shared.OrSpecification has no role.
- WARNING DDDLENS-103 se.citerus.dddsample.domain.shared.Specification has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (56 of 56 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 19 | `BookingService`, `BookingServiceImpl`, `CargoFactory`, `CargoInspectionService`, `CargoInspectionServiceImpl` |
| `technicalPackages` | 3 | `application.util..`, `com.pathfinder.config..`, `config..` |
| `nestedTypes` | 2 | `HandlingEvent.Type`, `Voyage.Builder` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/citerus/dddsample-core @ `d8b896254ed4e18ba8117dcd5bf9a54708bdeaaf`
- 94 source file(s) compiled, 0 skipped, 0 type(s) not available
