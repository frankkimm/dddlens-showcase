# Analysis of cargotracker

## Summary

| | |
|---|---|
| Application | cargotracker 3.1-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | layered (determined) |
| Base package | `org.eclipse.cargotracker` |
| Types in scope | 48 |
| with a role from the proposal | 34 |
| with a role from the code | 0 |
| without a role (open) | 14 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.36 | 0.36 | persistence entities (mandatory, fulfilled): 7 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 8 repositories |
| hexagonal | 0.00 | 0.61 | framework-free domain (mandatory, not fulfilled): 32 types in domain.. with framework references<br>aggregate (mandatory, fulfilled): 1 domain types with an identity held by no other<br>ports (mandatory, fulfilled): 2 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.66 | ports in both directions (mandatory, not fulfilled): 0 inbound and 2 outbound ports<br>adapters (mandatory, fulfilled): 13 types in the adapter packages<br>no aggregate (mandatory, not fulfilled): 1 domain types with an identity held by no other |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `values` | `domain.model.cargo.. class` | VALUE_OBJECT | 0 | 7: Cargo, Delivery, HandlingActivity, Itinerary, Leg, RouteSpecification, TrackingId | high | ANNOTATION Embeddable |
| `services` | `application.. *Service` | APPLICATION_SERVICE | 0 | 6: BookingService, CargoInspectionService, HandlingEventService, DefaultBookingService, DefaultCargoInspectionService, DefaultHandlingEventService | high |  |
| `primary-adapters` | `interfaces.. class *Service` | PRIMARY_ADAPTER | 0 | 2: RealtimeCargoTrackingService, HandlingReportService | high | ANNOTATION inbound interface; TYPE_KIND class |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `org.eclipse.cargotracker.domain.model.cargo.Cargo` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (CargoRepository) |
| `org.eclipse.cargotracker.domain.model.cargo.CargoRepository` | REPOSITORY | `aggregate: Cargo` | high | SIGNATURE stores (Cargo); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.domain.model.cargo.Leg` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (Itinerary) |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEvent` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (HandlingEventRepository) |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEventFactory` | DOMAIN_SERVICE |  | high | SIGNATURE creates (HandlingEvent); NAME_SUFFIX Factory; TYPE_KIND class |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEventRepository` | REPOSITORY | `aggregate: HandlingEvent` | high | SIGNATURE stores (HandlingEvent); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.domain.model.location.Location` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (LocationRepository) |
| `org.eclipse.cargotracker.domain.model.location.LocationRepository` | REPOSITORY | `aggregate: Location` | high | SIGNATURE stores (Location); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.domain.model.location.UnLocode` | VALUE_OBJECT |  | high | ANNOTATION Embeddable; SIGNATURE embedded in (Location) |
| `org.eclipse.cargotracker.domain.model.voyage.CarrierMovement` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (Schedule) |
| `org.eclipse.cargotracker.domain.model.voyage.Schedule` | VALUE_OBJECT |  | high | ANNOTATION Embeddable; SIGNATURE embedded in (Voyage) |
| `org.eclipse.cargotracker.domain.model.voyage.Voyage` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (VoyageRepository) |
| `org.eclipse.cargotracker.domain.model.voyage.VoyageNumber` | VALUE_OBJECT |  | high | ANNOTATION Embeddable; SIGNATURE embedded in (Voyage) |
| `org.eclipse.cargotracker.domain.model.voyage.VoyageRepository` | REPOSITORY | `aggregate: Voyage` | high | SIGNATURE stores (Voyage); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.domain.service.RoutingService` | APPLICATION_SERVICE |  | high | SIGNATURE implemented by (ExternalRoutingService); TYPE_KIND interface |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaCargoRepository` | REPOSITORY | `aggregate: Cargo` | high | SIGNATURE stores (Cargo); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaHandlingEventRepository` | REPOSITORY | `aggregate: HandlingEvent` | high | SIGNATURE stores (HandlingEvent); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaLocationRepository` | REPOSITORY | `aggregate: Location` | high | SIGNATURE stores (Location); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaVoyageRepository` | REPOSITORY | `aggregate: Voyage` | high | SIGNATURE stores (Voyage); NAME_SUFFIX Repository |
| `org.eclipse.cargotracker.infrastructure.routing.ExternalRoutingService` | APPLICATION_SERVICE |  | high | DEPENDENCY uses repositories; TYPE_KIND class |
| `org.eclipse.cargotracker.interfaces.booking.facade.internal.DefaultBookingServiceFacade` | APPLICATION_SERVICE |  | high | DEPENDENCY uses repositories; TYPE_KIND class |

## Scope and adapters

- Scope: `application..`, `domain..`, `infrastructure..`, `interfaces..`
- Roles inherited by implementations: no
- Adapter section: `in.package: interfaces..`
- Ignored packages:

| Pattern | Types | Confidence | Reason |
|---|---|---|---|
| `application.util..` | 4 | low (uncertain) | no type with a role |
| `domain.shared..` | 5 | low (uncertain) | no type with a role |
| `infrastructure.messaging.jms..` | 6 | low (uncertain) | no type with a role |
| `interfaces.booking.facade.dto..` | 6 | low (uncertain) | no type with a role |
| `interfaces.booking.facade.internal.assembler..` | 5 | low (uncertain) | no type with a role |
| `interfaces.booking.web..` | 9 | low (uncertain) | no type with a role |
| `interfaces.handling.file..` | 7 | low (uncertain) | no type with a role |
| `interfaces.tracking.web..` | 3 | low (uncertain) | no type with a role |

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role:
- `org.eclipse.cargotracker.application.ApplicationEvents`
- `org.eclipse.cargotracker.domain.model.handling.HandlingHistory`
- `org.eclipse.cargotracker.domain.model.location.SampleLocations`
- `org.eclipse.cargotracker.domain.model.voyage.SampleVoyages`
- `org.eclipse.cargotracker.infrastructure.events.cdi.CargoUpdated`
- `org.eclipse.cargotracker.interfaces.Coordinates`
- `org.eclipse.cargotracker.interfaces.CoordinatesFactory`
- `org.eclipse.cargotracker.interfaces.FacesConfiguration`
- `org.eclipse.cargotracker.interfaces.booking.facade.BookingServiceFacade`
- `org.eclipse.cargotracker.interfaces.booking.sse.LocationViewAdapter`
- `org.eclipse.cargotracker.interfaces.booking.sse.RealtimeCargoTrackingViewAdapter`
- `org.eclipse.cargotracker.interfaces.handling.HandlingEventRegistrationAttempt`
- `org.eclipse.cargotracker.interfaces.handling.mobile.EventLogger`
- `org.eclipse.cargotracker.interfaces.handling.rest.HandlingReport`

Findings of the self-check:
- WARNING DDDLENS-103 org.eclipse.cargotracker.application.ApplicationEvents has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.domain.model.handling.HandlingHistory has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.domain.model.location.SampleLocations has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.domain.model.voyage.SampleVoyages has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.infrastructure.events.cdi.CargoUpdated has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.Coordinates has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.CoordinatesFactory has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.FacesConfiguration has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.facade.BookingServiceFacade has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.sse.LocationViewAdapter has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.sse.RealtimeCargoTrackingViewAdapter has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.HandlingEventRegistrationAttempt has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.mobile.EventLogger has no role.
- WARNING DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.rest.HandlingReport has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (99 of 99 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 20 | `BookingService`, `CargoInspectionService`, `DefaultBookingService`, `DefaultBookingServiceFacade`, `DefaultCargoInspectionService` |
| `technicalPackages` | 2 | `application.util..`, `infrastructure.logging..` |
| `nestedTypes` | 2 | `HandlingEvent.Type`, `Voyage.Builder` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/eclipse-ee4j/cargotracker @ `4d26b8fd59a7f0bac6e42d5d19a8cd1b379353b5`
- 103 source file(s) compiled, 0 skipped, 0 type(s) not available
