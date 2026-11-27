# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 4 |
| ENTITY | 2 |
| VALUE_OBJECT | 8 |
| REPOSITORY | 8 |
| DOMAIN_SERVICE | 1 |
| APPLICATION_SERVICE | 9 |
| PRIMARY_ADAPTER | 2 |
| ERROR | 0 |
| WARNING | 15 |
| INFO | 3 |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.eclipse.cargotracker.application.BookingService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.application.CargoInspectionService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.application.HandlingEventService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.application.internal.DefaultBookingService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.application.internal.DefaultCargoInspectionService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.application.internal.DefaultHandlingEventService` | APPLICATION_SERVICE |  | YAML_RULE services (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.cargo.Cargo` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.cargo.Cargo] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `org.eclipse.cargotracker.domain.model.cargo.CargoRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.cargo.CargoRepository] |  |
| `org.eclipse.cargotracker.domain.model.cargo.Delivery` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.cargo.HandlingActivity` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.cargo.Itinerary` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.cargo.Leg` | ENTITY |  | YAML_CLASS classes[domain.model.cargo.Leg] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `org.eclipse.cargotracker.domain.model.cargo.RouteSpecification` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.cargo.TrackingId` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEvent` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.handling.HandlingEvent] |  |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEventFactory` | DOMAIN_SERVICE |  | YAML_CLASS classes[domain.model.handling.HandlingEventFactory] |  |
| `org.eclipse.cargotracker.domain.model.handling.HandlingEventRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.handling.HandlingEventRepository] |  |
| `org.eclipse.cargotracker.domain.model.location.Location` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.location.Location] |  |
| `org.eclipse.cargotracker.domain.model.location.LocationRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.location.LocationRepository] |  |
| `org.eclipse.cargotracker.domain.model.location.UnLocode` | VALUE_OBJECT |  | YAML_CLASS classes[domain.model.location.UnLocode] |  |
| `org.eclipse.cargotracker.domain.model.voyage.CarrierMovement` | ENTITY |  | YAML_CLASS classes[domain.model.voyage.CarrierMovement] |  |
| `org.eclipse.cargotracker.domain.model.voyage.Schedule` | VALUE_OBJECT |  | YAML_CLASS classes[domain.model.voyage.Schedule] |  |
| `org.eclipse.cargotracker.domain.model.voyage.Voyage` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.voyage.Voyage] |  |
| `org.eclipse.cargotracker.domain.model.voyage.VoyageNumber` | VALUE_OBJECT |  | YAML_CLASS classes[domain.model.voyage.VoyageNumber] |  |
| `org.eclipse.cargotracker.domain.model.voyage.VoyageRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.voyage.VoyageRepository] |  |
| `org.eclipse.cargotracker.domain.service.RoutingService` | APPLICATION_SERVICE |  | YAML_CLASS classes[domain.service.RoutingService] |  |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaCargoRepository` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.JpaCargoRepository] |  |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaHandlingEventRepository` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.JpaHandlingEventRepository] |  |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaLocationRepository` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.JpaLocationRepository] |  |
| `org.eclipse.cargotracker.infrastructure.persistence.jpa.JpaVoyageRepository` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.JpaVoyageRepository] |  |
| `org.eclipse.cargotracker.infrastructure.routing.ExternalRoutingService` | APPLICATION_SERVICE |  | YAML_CLASS classes[infrastructure.routing.ExternalRoutingService] |  |
| `org.eclipse.cargotracker.interfaces.booking.facade.internal.DefaultBookingServiceFacade` | APPLICATION_SERVICE |  | YAML_CLASS classes[interfaces.booking.facade.internal.DefaultBookingServiceFacade] |  |
| `org.eclipse.cargotracker.interfaces.booking.sse.RealtimeCargoTrackingService` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.eclipse.cargotracker.interfaces.handling.rest.HandlingReportService` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| BookingService | WRITE |  | DefaultBookingServiceFacade |  | Cargo (W), Location (R), Voyage (R) | table `cargo` (W), table `location` (R), table `voyage` (R) | TransitEdge (unassigned type), TransitPath (unassigned type) |
| CargoInspectionService | WRITE |  | CargoHandledConsumer |  | Cargo (W), HandlingEvent (R) | table `cargo` (W), table `handlingevent` (R) |  |
| HandlingEventService | WRITE |  | HandlingEventRegistrationAttemptConsumer |  | Cargo (R), HandlingEvent (W), Location (R), Voyage (R) | table `cargo` (R), table `handlingevent` (W), table `location` (R), table `voyage` (R) |  |
| CargoHandledConsumer | UNKNOWN |  |  |  | Cargo (W), HandlingEvent (R) | table `cargo` (W), table `handlingevent` (R) |  |
| DeliveredCargoConsumer | UNKNOWN |  |  |  |  |  |  |
| HandlingEventRegistrationAttemptConsumer | UNKNOWN |  |  |  | Cargo (R), HandlingEvent (W), Location (R), Voyage (R) | table `cargo` (R), table `handlingevent` (W), table `location` (R), table `voyage` (R) | HandlingEventRegistrationAttempt (unassigned type) |
| MisdirectedCargoConsumer | UNKNOWN |  |  |  |  |  |  |
| RejectedRegistrationAttemptsConsumer | UNKNOWN |  |  |  |  |  |  |

### Use cases per table

| Endpoint | Use cases |
|---|---|
| `cargo` | BookingService, CargoHandledConsumer, CargoInspectionService, HandlingEventRegistrationAttemptConsumer, HandlingEventService |
| `handlingevent` | CargoHandledConsumer, CargoInspectionService, HandlingEventRegistrationAttemptConsumer, HandlingEventService |
| `location` | BookingService, HandlingEventRegistrationAttemptConsumer, HandlingEventService |
| `voyage` | BookingService, HandlingEventRegistrationAttemptConsumer, HandlingEventService |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.application.ApplicationEvents has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.domain.model.handling.HandlingHistory has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.domain.model.location.SampleLocations has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.domain.model.voyage.SampleVoyages has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.infrastructure.events.cdi.CargoUpdated has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.infrastructure.logging.LoggerProducer has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.Coordinates has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.CoordinatesFactory has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.FacesConfiguration has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.facade.BookingServiceFacade has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.sse.LocationViewAdapter has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.booking.sse.RealtimeCargoTrackingViewAdapter has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.HandlingEventRegistrationAttempt has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.mobile.EventLogger has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.eclipse.cargotracker.interfaces.handling.rest.HandlingReport has no role. |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case BookingService: the chain ends at TransitEdge (unassigned type). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case BookingService: the chain ends at TransitPath (unassigned type). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case HandlingEventRegistrationAttemptConsumer: the chain ends at HandlingEventRegistrationAttempt (unassigned type). |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/eclipse-ee4j/cargotracker @ `4d26b8fd59a7f0bac6e42d5d19a8cd1b379353b5`
- 103 source file(s) compiled, 0 skipped, 0 type(s) not available
