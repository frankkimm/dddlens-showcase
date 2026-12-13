# dddsample – diagrams

dddsample 2.0-SNAPSHOT · dddlens 0.3.0-SNAPSHOT

- [Sequence diagrams](#sequence-diagrams)
  - [Sequence BookingServiceImpl](#sequence-bookingserviceimpl)
  - [Sequence CargoInspectionServiceImpl](#sequence-cargoinspectionserviceimpl)
  - [Sequence HandlingEventServiceImpl](#sequence-handlingeventserviceimpl)
- [Domain model](#domain-model)
  - [Overview](#overview)
  - [Aggregate Cargo](#aggregate-cargo)
  - [Aggregate HandlingEvent](#aggregate-handlingevent)
  - [Aggregate Location](#aggregate-location)
  - [Aggregate Voyage](#aggregate-voyage)
- [Inbound adapters](#inbound-adapters)
  - [Inbound adapter overview](#inbound-adapter-overview)
  - [Inbound adapter BookingServiceFacadeImpl](#inbound-adapter-bookingservicefacadeimpl)
  - [Inbound adapter CargoAdminController](#inbound-adapter-cargoadmincontroller)
  - [Inbound adapter HandlingReportServiceImpl](#inbound-adapter-handlingreportserviceimpl)
  - [Inbound adapter CargoTrackingController](#inbound-adapter-cargotrackingcontroller)
  - [Inbound adapter CargoTrackingRestService](#inbound-adapter-cargotrackingrestservice)
- [Outbound adapters](#outbound-adapters)
  - [Outbound adapter overview](#outbound-adapter-overview)
- [Use cases](#use-cases)
  - [Use case BookingService](#use-case-bookingservice)
  - [Use case CargoInspectionService](#use-case-cargoinspectionservice)
  - [Use case HandlingEventService](#use-case-handlingeventservice)

## Sequence diagrams

### Sequence BookingServiceImpl

[![Sequence BookingServiceImpl](sequences/sequence-BookingServiceImpl.plantuml.svg)](sequences/sequence-BookingServiceImpl.plantuml.svg)

[PlantUML](sequences/sequence-BookingServiceImpl.puml)

### Sequence CargoInspectionServiceImpl

[![Sequence CargoInspectionServiceImpl](sequences/sequence-CargoInspectionServiceImpl.plantuml.svg)](sequences/sequence-CargoInspectionServiceImpl.plantuml.svg)

[PlantUML](sequences/sequence-CargoInspectionServiceImpl.puml)

### Sequence HandlingEventServiceImpl

[![Sequence HandlingEventServiceImpl](sequences/sequence-HandlingEventServiceImpl.plantuml.svg)](sequences/sequence-HandlingEventServiceImpl.plantuml.svg)

[PlantUML](sequences/sequence-HandlingEventServiceImpl.puml)

## Domain model

### Overview

[![Overview](domain/overview.plantuml.svg)](domain/overview.plantuml.svg)

[PlantUML](domain/overview.puml)

### Aggregate Cargo

[![Aggregate Cargo](domain/aggregate-Cargo.plantuml.svg)](domain/aggregate-Cargo.plantuml.svg)

[PlantUML](domain/aggregate-Cargo.puml)

### Aggregate HandlingEvent

[![Aggregate HandlingEvent](domain/aggregate-HandlingEvent.plantuml.svg)](domain/aggregate-HandlingEvent.plantuml.svg)

[PlantUML](domain/aggregate-HandlingEvent.puml)

### Aggregate Location

[![Aggregate Location](domain/aggregate-Location.plantuml.svg)](domain/aggregate-Location.plantuml.svg)

[PlantUML](domain/aggregate-Location.puml)

### Aggregate Voyage

[![Aggregate Voyage](domain/aggregate-Voyage.plantuml.svg)](domain/aggregate-Voyage.plantuml.svg)

[PlantUML](domain/aggregate-Voyage.puml)

## Inbound adapters

### Inbound adapter overview

[![Inbound adapter overview](adapter-in/adapter-in-overview.plantuml.svg)](adapter-in/adapter-in-overview.plantuml.svg)

[PlantUML](adapter-in/adapter-in-overview.puml)

### Inbound adapter BookingServiceFacadeImpl

[![Inbound adapter BookingServiceFacadeImpl](adapter-in/adapter-in-BookingServiceFacadeImpl.plantuml.svg)](adapter-in/adapter-in-BookingServiceFacadeImpl.plantuml.svg)

[PlantUML](adapter-in/adapter-in-BookingServiceFacadeImpl.puml)

### Inbound adapter CargoAdminController

[![Inbound adapter CargoAdminController](adapter-in/adapter-in-CargoAdminController.plantuml.svg)](adapter-in/adapter-in-CargoAdminController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-CargoAdminController.puml)

### Inbound adapter HandlingReportServiceImpl

[![Inbound adapter HandlingReportServiceImpl](adapter-in/adapter-in-HandlingReportServiceImpl.plantuml.svg)](adapter-in/adapter-in-HandlingReportServiceImpl.plantuml.svg)

[PlantUML](adapter-in/adapter-in-HandlingReportServiceImpl.puml)

### Inbound adapter CargoTrackingController

[![Inbound adapter CargoTrackingController](adapter-in/adapter-in-CargoTrackingController.plantuml.svg)](adapter-in/adapter-in-CargoTrackingController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-CargoTrackingController.puml)

### Inbound adapter CargoTrackingRestService

[![Inbound adapter CargoTrackingRestService](adapter-in/adapter-in-CargoTrackingRestService.plantuml.svg)](adapter-in/adapter-in-CargoTrackingRestService.plantuml.svg)

[PlantUML](adapter-in/adapter-in-CargoTrackingRestService.puml)

## Outbound adapters

### Outbound adapter overview

[![Outbound adapter overview](adapter-out/adapter-out-overview.plantuml.svg)](adapter-out/adapter-out-overview.plantuml.svg)

[PlantUML](adapter-out/adapter-out-overview.puml)

## Use cases

### Use case BookingService

[![Use case BookingService](use-cases/use-case-BookingService.plantuml.svg)](use-cases/use-case-BookingService.plantuml.svg)

[PlantUML](use-cases/use-case-BookingService.puml)

### Use case CargoInspectionService

[![Use case CargoInspectionService](use-cases/use-case-CargoInspectionService.plantuml.svg)](use-cases/use-case-CargoInspectionService.plantuml.svg)

[PlantUML](use-cases/use-case-CargoInspectionService.puml)

### Use case HandlingEventService

[![Use case HandlingEventService](use-cases/use-case-HandlingEventService.plantuml.svg)](use-cases/use-case-HandlingEventService.plantuml.svg)

[PlantUML](use-cases/use-case-HandlingEventService.puml)
