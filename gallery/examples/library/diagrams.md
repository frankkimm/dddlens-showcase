# library – diagrams

library 0.0.1-SNAPSHOT · dddlens 0.3.0-SNAPSHOT

- [Sequence diagrams](#sequence-diagrams)
  - [Sequence CheckingOutBookOnHold](#sequence-checkingoutbookonhold)
  - [Sequence CancelingHold](#sequence-cancelinghold)
  - [Sequence PlacingOnHold](#sequence-placingonhold)
- [Domain model](#domain-model)
  - [Overview](#overview)
  - [Aggregate AvailableBook](#aggregate-availablebook)
  - [Aggregate BookOnHold](#aggregate-bookonhold)
  - [Aggregate CheckedOutBook](#aggregate-checkedoutbook)
  - [Aggregate ExpiredHold](#aggregate-expiredhold)
  - [Aggregate OverdueCheckout](#aggregate-overduecheckout)
  - [Aggregate Hold](#aggregate-hold)
  - [Aggregate PatronInformation](#aggregate-patroninformation)
- [Inbound adapters](#inbound-adapters)
  - [Inbound adapter overview](#inbound-adapter-overview)
  - [Inbound adapter PatronProfileController](#inbound-adapter-patronprofilecontroller)
- [Outbound adapters](#outbound-adapters)
  - [Outbound adapter overview](#outbound-adapter-overview)
  - [Outbound adapter other](#outbound-adapter-other)
- [Use cases](#use-cases)
  - [Use case CheckingOutBookOnHold](#use-case-checkingoutbookonhold)
  - [Use case CancelingHold](#use-case-cancelinghold)
  - [Use case PlacingOnHold](#use-case-placingonhold)

## Sequence diagrams

### Sequence CheckingOutBookOnHold

[![Sequence CheckingOutBookOnHold](sequences/sequence-CheckingOutBookOnHold.plantuml.svg)](sequences/sequence-CheckingOutBookOnHold.plantuml.svg)

[PlantUML](sequences/sequence-CheckingOutBookOnHold.puml)

### Sequence CancelingHold

[![Sequence CancelingHold](sequences/sequence-CancelingHold.plantuml.svg)](sequences/sequence-CancelingHold.plantuml.svg)

[PlantUML](sequences/sequence-CancelingHold.puml)

### Sequence PlacingOnHold

[![Sequence PlacingOnHold](sequences/sequence-PlacingOnHold.plantuml.svg)](sequences/sequence-PlacingOnHold.plantuml.svg)

[PlantUML](sequences/sequence-PlacingOnHold.puml)

## Domain model

### Overview

[![Overview](domain/overview.plantuml.svg)](domain/overview.plantuml.svg)

[PlantUML](domain/overview.puml)

### Aggregate AvailableBook

[![Aggregate AvailableBook](domain/aggregate-AvailableBook.plantuml.svg)](domain/aggregate-AvailableBook.plantuml.svg)

[PlantUML](domain/aggregate-AvailableBook.puml)

### Aggregate BookOnHold

[![Aggregate BookOnHold](domain/aggregate-BookOnHold.plantuml.svg)](domain/aggregate-BookOnHold.plantuml.svg)

[PlantUML](domain/aggregate-BookOnHold.puml)

### Aggregate CheckedOutBook

[![Aggregate CheckedOutBook](domain/aggregate-CheckedOutBook.plantuml.svg)](domain/aggregate-CheckedOutBook.plantuml.svg)

[PlantUML](domain/aggregate-CheckedOutBook.puml)

### Aggregate ExpiredHold

[![Aggregate ExpiredHold](domain/aggregate-ExpiredHold.plantuml.svg)](domain/aggregate-ExpiredHold.plantuml.svg)

[PlantUML](domain/aggregate-ExpiredHold.puml)

### Aggregate OverdueCheckout

[![Aggregate OverdueCheckout](domain/aggregate-OverdueCheckout.plantuml.svg)](domain/aggregate-OverdueCheckout.plantuml.svg)

[PlantUML](domain/aggregate-OverdueCheckout.puml)

### Aggregate Hold

[![Aggregate Hold](domain/aggregate-Hold.plantuml.svg)](domain/aggregate-Hold.plantuml.svg)

[PlantUML](domain/aggregate-Hold.puml)

### Aggregate PatronInformation

[![Aggregate PatronInformation](domain/aggregate-PatronInformation.plantuml.svg)](domain/aggregate-PatronInformation.plantuml.svg)

[PlantUML](domain/aggregate-PatronInformation.puml)

## Inbound adapters

### Inbound adapter overview

[![Inbound adapter overview](adapter-in/adapter-in-overview.plantuml.svg)](adapter-in/adapter-in-overview.plantuml.svg)

[PlantUML](adapter-in/adapter-in-overview.puml)

### Inbound adapter PatronProfileController

[![Inbound adapter PatronProfileController](adapter-in/adapter-in-PatronProfileController.plantuml.svg)](adapter-in/adapter-in-PatronProfileController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-PatronProfileController.puml)

## Outbound adapters

### Outbound adapter overview

[![Outbound adapter overview](adapter-out/adapter-out-overview.plantuml.svg)](adapter-out/adapter-out-overview.plantuml.svg)

[PlantUML](adapter-out/adapter-out-overview.puml)

### Outbound adapter other

[![Outbound adapter other](adapter-out/adapter-out-other.plantuml.svg)](adapter-out/adapter-out-other.plantuml.svg)

[PlantUML](adapter-out/adapter-out-other.puml)

## Use cases

### Use case CheckingOutBookOnHold

[![Use case CheckingOutBookOnHold](use-cases/use-case-CheckingOutBookOnHold.plantuml.svg)](use-cases/use-case-CheckingOutBookOnHold.plantuml.svg)

[PlantUML](use-cases/use-case-CheckingOutBookOnHold.puml)

### Use case CancelingHold

[![Use case CancelingHold](use-cases/use-case-CancelingHold.plantuml.svg)](use-cases/use-case-CancelingHold.plantuml.svg)

[PlantUML](use-cases/use-case-CancelingHold.puml)

### Use case PlacingOnHold

[![Use case PlacingOnHold](use-cases/use-case-PlacingOnHold.plantuml.svg)](use-cases/use-case-PlacingOnHold.plantuml.svg)

[PlantUML](use-cases/use-case-PlacingOnHold.puml)
