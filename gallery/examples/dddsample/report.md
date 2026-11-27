# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 4 |
| ENTITY | 2 |
| VALUE_OBJECT | 9 |
| REPOSITORY | 8 |
| DOMAIN_SERVICE | 2 |
| APPLICATION_SERVICE | 8 |
| PRIMARY_ADAPTER | 4 |
| ERROR | 0 |
| WARNING | 7 |
| INFO | 4 |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `se.citerus.dddsample.application.BookingService` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `se.citerus.dddsample.application.CargoInspectionService` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `se.citerus.dddsample.application.HandlingEventService` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `se.citerus.dddsample.application.impl.BookingServiceImpl` | APPLICATION_SERVICE |  | YAML_RULE application-services (priority 0) |  |
| `se.citerus.dddsample.application.impl.CargoInspectionServiceImpl` | APPLICATION_SERVICE |  | YAML_RULE application-services (priority 0) |  |
| `se.citerus.dddsample.application.impl.HandlingEventServiceImpl` | APPLICATION_SERVICE |  | YAML_RULE application-services (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.Cargo` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.cargo.Cargo] |  |
| `se.citerus.dddsample.domain.model.cargo.CargoFactory` | DOMAIN_SERVICE |  | YAML_RULE domain-services (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.CargoRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.cargo.CargoRepository] |  |
| `se.citerus.dddsample.domain.model.cargo.Delivery` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.HandlingActivity` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.Itinerary` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.Leg` | ENTITY |  | YAML_CLASS classes[domain.model.cargo.Leg] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `se.citerus.dddsample.domain.model.cargo.RouteSpecification` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.cargo.TrackingId` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.handling.HandlingEvent` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.handling.HandlingEvent] |  |
| `se.citerus.dddsample.domain.model.handling.HandlingEventFactory` | DOMAIN_SERVICE |  | YAML_RULE domain-services (priority 0) |  |
| `se.citerus.dddsample.domain.model.handling.HandlingEventRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.handling.HandlingEventRepository] |  |
| `se.citerus.dddsample.domain.model.handling.HandlingHistory` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.location.Location` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.location.Location] |  |
| `se.citerus.dddsample.domain.model.location.LocationRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.location.LocationRepository] |  |
| `se.citerus.dddsample.domain.model.location.UnLocode` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.voyage.CarrierMovement` | ENTITY |  | YAML_CLASS classes[domain.model.voyage.CarrierMovement] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `se.citerus.dddsample.domain.model.voyage.Schedule` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.voyage.Voyage` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.model.voyage.Voyage] |  |
| `se.citerus.dddsample.domain.model.voyage.VoyageNumber` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `se.citerus.dddsample.domain.model.voyage.VoyageRepository` | REPOSITORY |  | YAML_CLASS classes[domain.model.voyage.VoyageRepository] |  |
| `se.citerus.dddsample.domain.service.RoutingService` | APPLICATION_SERVICE |  | YAML_CLASS classes[domain.service.RoutingService] |  |
| `se.citerus.dddsample.infrastructure.persistence.jpa.CargoRepositoryJPA` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.CargoRepositoryJPA] |  |
| `se.citerus.dddsample.infrastructure.persistence.jpa.HandlingEventRepositoryJPA` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.HandlingEventRepositoryJPA] |  |
| `se.citerus.dddsample.infrastructure.persistence.jpa.LocationRepositoryJPA` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.LocationRepositoryJPA] |  |
| `se.citerus.dddsample.infrastructure.persistence.jpa.VoyageRepositoryJPA` | REPOSITORY |  | YAML_CLASS classes[infrastructure.persistence.jpa.VoyageRepositoryJPA] |  |
| `se.citerus.dddsample.infrastructure.routing.ExternalRoutingService` | APPLICATION_SERVICE |  | YAML_CLASS classes[infrastructure.routing.ExternalRoutingService] |  |
| `se.citerus.dddsample.interfaces.booking.web.CargoAdminController` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `se.citerus.dddsample.interfaces.handling.ws.HandlingReportServiceImpl` |  | PRIMARY_ADAPTER | YAML_CLASS classes[interfaces.handling.ws.HandlingReportServiceImpl] |  |
| `se.citerus.dddsample.interfaces.tracking.CargoTrackingController` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `se.citerus.dddsample.interfaces.tracking.ws.CargoTrackingRestService` |  | PRIMARY_ADAPTER | YAML_CLASS classes[interfaces.tracking.ws.CargoTrackingRestService] |  |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| BookingService | WRITE |  | BookingServiceFacadeImpl |  | Cargo (W), Location (R), Voyage (R) | table `cargo` (W), table `location` (R), table `voyage` (R) | TransitEdge (unassigned type), TransitPath (unassigned type) |
| CargoInspectionService | WRITE |  |  |  | Cargo (W), HandlingEvent (R) | table `cargo` (W), table `handlingevent` (R) | CargoInspectionService (no inbound adapter) |
| HandlingEventService | WRITE |  |  |  | Cargo (R), HandlingEvent (W), Location (R), Voyage (R) | table `cargo` (R), table `handlingevent` (W), table `location` (R), table `voyage` (R) | HandlingEventService (no inbound adapter) |

### Use cases per table

| Endpoint | Use cases |
|---|---|
| `cargo` | BookingService, CargoInspectionService, HandlingEventService |
| `handlingevent` | CargoInspectionService, HandlingEventService |
| `location` | BookingService, HandlingEventService |
| `voyage` | BookingService, HandlingEventService |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.application.ApplicationEvents has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.application.util.DateUtils has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.domain.shared.AbstractSpecification has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.domain.shared.AndSpecification has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.domain.shared.NotSpecification has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.domain.shared.OrSpecification has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 se.citerus.dddsample.domain.shared.Specification has no role. |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case BookingService: the chain ends at TransitEdge (unassigned type). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case BookingService: the chain ends at TransitPath (unassigned type). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case CargoInspectionService: the chain ends at CargoInspectionService (no inbound adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case HandlingEventService: the chain ends at HandlingEventService (no inbound adapter). |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/citerus/dddsample-core @ `d8b896254ed4e18ba8117dcd5bf9a54708bdeaaf`
- 94 source file(s) compiled, 0 skipped, 0 type(s) not available
