# cargotracker – diagrams

cargotracker 3.1-SNAPSHOT · dddlens 0.3.0-SNAPSHOT

- [Sequence diagrams](#sequence-diagrams)
  - [Sequence DefaultBooking](#sequence-defaultbooking)
  - [Sequence DefaultCargoInspection](#sequence-defaultcargoinspection)
  - [Sequence DefaultHandlingEvent](#sequence-defaulthandlingevent)
- [Domain model](#domain-model)
  - [Overview](#overview)
  - [Aggregate Cargo](#aggregate-cargo)
  - [Aggregate HandlingEvent](#aggregate-handlingevent)
  - [Aggregate Location](#aggregate-location)
  - [Aggregate Voyage](#aggregate-voyage)
- [Inbound adapters](#inbound-adapters)
  - [Inbound adapter overview](#inbound-adapter-overview)
  - [Inbound adapter CargoHandledConsumer](#inbound-adapter-cargohandledconsumer)
  - [Inbound adapter DeliveredCargoConsumer](#inbound-adapter-deliveredcargoconsumer)
  - [Inbound adapter HandlingEventRegistrationAttemptConsumer](#inbound-adapter-handlingeventregistrationattemptconsumer)
  - [Inbound adapter MisdirectedCargoConsumer](#inbound-adapter-misdirectedcargoconsumer)
  - [Inbound adapter RejectedRegistrationAttemptsConsumer](#inbound-adapter-rejectedregistrationattemptsconsumer)
  - [Inbound adapter DefaultBookingServiceFacade](#inbound-adapter-defaultbookingservicefacade)
  - [Inbound adapter RealtimeCargoTrackingService](#inbound-adapter-realtimecargotrackingservice)
  - [Inbound adapter HandlingReportService](#inbound-adapter-handlingreportservice)
- [Outbound adapters](#outbound-adapters)
  - [Outbound adapter overview](#outbound-adapter-overview)
- [Use cases](#use-cases)
  - [Use case BookingService](#use-case-bookingservice)
  - [Use case CargoInspectionService](#use-case-cargoinspectionservice)
  - [Use case HandlingEventService](#use-case-handlingeventservice)
  - [Use case CargoHandledConsumer](#use-case-cargohandledconsumer)
  - [Use case DeliveredCargoConsumer](#use-case-deliveredcargoconsumer)
  - [Use case HandlingEventRegistrationAttemptConsumer](#use-case-handlingeventregistrationattemptconsumer)
  - [Use case MisdirectedCargoConsumer](#use-case-misdirectedcargoconsumer)
  - [Use case RejectedRegistrationAttemptsConsumer](#use-case-rejectedregistrationattemptsconsumer)

## Sequence diagrams

### Sequence DefaultBooking

[![Sequence DefaultBooking](sequences/sequence-DefaultBooking.plantuml.svg)](sequences/sequence-DefaultBooking.plantuml.svg)

[PlantUML](sequences/sequence-DefaultBooking.puml)

### Sequence DefaultCargoInspection

[![Sequence DefaultCargoInspection](sequences/sequence-DefaultCargoInspection.plantuml.svg)](sequences/sequence-DefaultCargoInspection.plantuml.svg)

[PlantUML](sequences/sequence-DefaultCargoInspection.puml)

### Sequence DefaultHandlingEvent

[![Sequence DefaultHandlingEvent](sequences/sequence-DefaultHandlingEvent.plantuml.svg)](sequences/sequence-DefaultHandlingEvent.plantuml.svg)

[PlantUML](sequences/sequence-DefaultHandlingEvent.puml)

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

### Inbound adapter CargoHandledConsumer

[![Inbound adapter CargoHandledConsumer](adapter-in/adapter-in-CargoHandledConsumer.plantuml.svg)](adapter-in/adapter-in-CargoHandledConsumer.plantuml.svg)

[PlantUML](adapter-in/adapter-in-CargoHandledConsumer.puml)

### Inbound adapter DeliveredCargoConsumer

[![Inbound adapter DeliveredCargoConsumer](adapter-in/adapter-in-DeliveredCargoConsumer.plantuml.svg)](adapter-in/adapter-in-DeliveredCargoConsumer.plantuml.svg)

[PlantUML](adapter-in/adapter-in-DeliveredCargoConsumer.puml)

### Inbound adapter HandlingEventRegistrationAttemptConsumer

[![Inbound adapter HandlingEventRegistrationAttemptConsumer](adapter-in/adapter-in-HandlingEventRegistrationAttemptConsumer.plantuml.svg)](adapter-in/adapter-in-HandlingEventRegistrationAttemptConsumer.plantuml.svg)

[PlantUML](adapter-in/adapter-in-HandlingEventRegistrationAttemptConsumer.puml)

### Inbound adapter MisdirectedCargoConsumer

[![Inbound adapter MisdirectedCargoConsumer](adapter-in/adapter-in-MisdirectedCargoConsumer.plantuml.svg)](adapter-in/adapter-in-MisdirectedCargoConsumer.plantuml.svg)

[PlantUML](adapter-in/adapter-in-MisdirectedCargoConsumer.puml)

### Inbound adapter RejectedRegistrationAttemptsConsumer

[![Inbound adapter RejectedRegistrationAttemptsConsumer](adapter-in/adapter-in-RejectedRegistrationAttemptsConsumer.plantuml.svg)](adapter-in/adapter-in-RejectedRegistrationAttemptsConsumer.plantuml.svg)

[PlantUML](adapter-in/adapter-in-RejectedRegistrationAttemptsConsumer.puml)

### Inbound adapter DefaultBookingServiceFacade

[![Inbound adapter DefaultBookingServiceFacade](adapter-in/adapter-in-DefaultBookingServiceFacade.plantuml.svg)](adapter-in/adapter-in-DefaultBookingServiceFacade.plantuml.svg)

[PlantUML](adapter-in/adapter-in-DefaultBookingServiceFacade.puml)

### Inbound adapter RealtimeCargoTrackingService

[![Inbound adapter RealtimeCargoTrackingService](adapter-in/adapter-in-RealtimeCargoTrackingService.plantuml.svg)](adapter-in/adapter-in-RealtimeCargoTrackingService.plantuml.svg)

[PlantUML](adapter-in/adapter-in-RealtimeCargoTrackingService.puml)

### Inbound adapter HandlingReportService

[![Inbound adapter HandlingReportService](adapter-in/adapter-in-HandlingReportService.plantuml.svg)](adapter-in/adapter-in-HandlingReportService.plantuml.svg)

[PlantUML](adapter-in/adapter-in-HandlingReportService.puml)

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

### Use case CargoHandledConsumer

[![Use case CargoHandledConsumer](use-cases/use-case-CargoHandledConsumer.plantuml.svg)](use-cases/use-case-CargoHandledConsumer.plantuml.svg)

[PlantUML](use-cases/use-case-CargoHandledConsumer.puml)

### Use case DeliveredCargoConsumer

[![Use case DeliveredCargoConsumer](use-cases/use-case-DeliveredCargoConsumer.plantuml.svg)](use-cases/use-case-DeliveredCargoConsumer.plantuml.svg)

[PlantUML](use-cases/use-case-DeliveredCargoConsumer.puml)

### Use case HandlingEventRegistrationAttemptConsumer

[![Use case HandlingEventRegistrationAttemptConsumer](use-cases/use-case-HandlingEventRegistrationAttemptConsumer.plantuml.svg)](use-cases/use-case-HandlingEventRegistrationAttemptConsumer.plantuml.svg)

[PlantUML](use-cases/use-case-HandlingEventRegistrationAttemptConsumer.puml)

### Use case MisdirectedCargoConsumer

[![Use case MisdirectedCargoConsumer](use-cases/use-case-MisdirectedCargoConsumer.plantuml.svg)](use-cases/use-case-MisdirectedCargoConsumer.plantuml.svg)

[PlantUML](use-cases/use-case-MisdirectedCargoConsumer.puml)

### Use case RejectedRegistrationAttemptsConsumer

[![Use case RejectedRegistrationAttemptsConsumer](use-cases/use-case-RejectedRegistrationAttemptsConsumer.plantuml.svg)](use-cases/use-case-RejectedRegistrationAttemptsConsumer.plantuml.svg)

[PlantUML](use-cases/use-case-RejectedRegistrationAttemptsConsumer.puml)
