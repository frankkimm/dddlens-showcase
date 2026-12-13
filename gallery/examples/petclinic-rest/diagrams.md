# petclinic-rest – diagrams

petclinic-rest 4.0.2 · dddlens 0.3.0-SNAPSHOT

- [Sequence diagrams](#sequence-diagrams)
  - [Sequence ClinicServiceImpl](#sequence-clinicserviceimpl)
  - [Sequence UserServiceImpl](#sequence-userserviceimpl)
- [Domain model](#domain-model)
  - [Overview](#overview)
  - [Aggregate Owner](#aggregate-owner)
  - [Aggregate Pet](#aggregate-pet)
  - [Aggregate PetType](#aggregate-pettype)
  - [Aggregate Specialty](#aggregate-specialty)
  - [Aggregate User](#aggregate-user)
  - [Aggregate Vet](#aggregate-vet)
  - [Aggregate Visit](#aggregate-visit)
- [Inbound adapters](#inbound-adapters)
  - [Inbound adapter overview](#inbound-adapter-overview)
  - [Inbound adapter OwnerRestControllerV1](#inbound-adapter-ownerrestcontrollerv1)
  - [Inbound adapter PetRestControllerV1](#inbound-adapter-petrestcontrollerv1)
  - [Inbound adapter PetTypeRestControllerV1](#inbound-adapter-pettyperestcontrollerv1)
  - [Inbound adapter RootRestControllerV1](#inbound-adapter-rootrestcontrollerv1)
  - [Inbound adapter SpecialtyRestControllerV1](#inbound-adapter-specialtyrestcontrollerv1)
  - [Inbound adapter UserRestControllerV1](#inbound-adapter-userrestcontrollerv1)
  - [Inbound adapter VetRestControllerV1](#inbound-adapter-vetrestcontrollerv1)
  - [Inbound adapter VisitRestControllerV1](#inbound-adapter-visitrestcontrollerv1)
  - [Inbound adapter OwnerRestControllerV2](#inbound-adapter-ownerrestcontrollerv2)
  - [Inbound adapter PetRestControllerV2](#inbound-adapter-petrestcontrollerv2)
- [Outbound adapters](#outbound-adapters)
  - [Outbound adapter overview](#outbound-adapter-overview)
- [Use cases](#use-cases)
  - [Use case ClinicService](#use-case-clinicservice)
  - [Use case UserService](#use-case-userservice)

## Sequence diagrams

### Sequence ClinicServiceImpl

[![Sequence ClinicServiceImpl](sequences/sequence-ClinicServiceImpl.plantuml.svg)](sequences/sequence-ClinicServiceImpl.plantuml.svg)

[PlantUML](sequences/sequence-ClinicServiceImpl.puml)

### Sequence UserServiceImpl

[![Sequence UserServiceImpl](sequences/sequence-UserServiceImpl.plantuml.svg)](sequences/sequence-UserServiceImpl.plantuml.svg)

[PlantUML](sequences/sequence-UserServiceImpl.puml)

## Domain model

### Overview

[![Overview](domain/overview.plantuml.svg)](domain/overview.plantuml.svg)

[PlantUML](domain/overview.puml)

### Aggregate Owner

[![Aggregate Owner](domain/aggregate-Owner.plantuml.svg)](domain/aggregate-Owner.plantuml.svg)

[PlantUML](domain/aggregate-Owner.puml)

### Aggregate Pet

[![Aggregate Pet](domain/aggregate-Pet.plantuml.svg)](domain/aggregate-Pet.plantuml.svg)

[PlantUML](domain/aggregate-Pet.puml)

### Aggregate PetType

[![Aggregate PetType](domain/aggregate-PetType.plantuml.svg)](domain/aggregate-PetType.plantuml.svg)

[PlantUML](domain/aggregate-PetType.puml)

### Aggregate Specialty

[![Aggregate Specialty](domain/aggregate-Specialty.plantuml.svg)](domain/aggregate-Specialty.plantuml.svg)

[PlantUML](domain/aggregate-Specialty.puml)

### Aggregate User

[![Aggregate User](domain/aggregate-User.plantuml.svg)](domain/aggregate-User.plantuml.svg)

[PlantUML](domain/aggregate-User.puml)

### Aggregate Vet

[![Aggregate Vet](domain/aggregate-Vet.plantuml.svg)](domain/aggregate-Vet.plantuml.svg)

[PlantUML](domain/aggregate-Vet.puml)

### Aggregate Visit

[![Aggregate Visit](domain/aggregate-Visit.plantuml.svg)](domain/aggregate-Visit.plantuml.svg)

[PlantUML](domain/aggregate-Visit.puml)

## Inbound adapters

### Inbound adapter overview

[![Inbound adapter overview](adapter-in/adapter-in-overview.plantuml.svg)](adapter-in/adapter-in-overview.plantuml.svg)

[PlantUML](adapter-in/adapter-in-overview.puml)

### Inbound adapter OwnerRestControllerV1

[![Inbound adapter OwnerRestControllerV1](adapter-in/adapter-in-OwnerRestControllerV1.plantuml.svg)](adapter-in/adapter-in-OwnerRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-OwnerRestControllerV1.puml)

### Inbound adapter PetRestControllerV1

[![Inbound adapter PetRestControllerV1](adapter-in/adapter-in-PetRestControllerV1.plantuml.svg)](adapter-in/adapter-in-PetRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-PetRestControllerV1.puml)

### Inbound adapter PetTypeRestControllerV1

[![Inbound adapter PetTypeRestControllerV1](adapter-in/adapter-in-PetTypeRestControllerV1.plantuml.svg)](adapter-in/adapter-in-PetTypeRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-PetTypeRestControllerV1.puml)

### Inbound adapter RootRestControllerV1

[![Inbound adapter RootRestControllerV1](adapter-in/adapter-in-RootRestControllerV1.plantuml.svg)](adapter-in/adapter-in-RootRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-RootRestControllerV1.puml)

### Inbound adapter SpecialtyRestControllerV1

[![Inbound adapter SpecialtyRestControllerV1](adapter-in/adapter-in-SpecialtyRestControllerV1.plantuml.svg)](adapter-in/adapter-in-SpecialtyRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SpecialtyRestControllerV1.puml)

### Inbound adapter UserRestControllerV1

[![Inbound adapter UserRestControllerV1](adapter-in/adapter-in-UserRestControllerV1.plantuml.svg)](adapter-in/adapter-in-UserRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-UserRestControllerV1.puml)

### Inbound adapter VetRestControllerV1

[![Inbound adapter VetRestControllerV1](adapter-in/adapter-in-VetRestControllerV1.plantuml.svg)](adapter-in/adapter-in-VetRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-VetRestControllerV1.puml)

### Inbound adapter VisitRestControllerV1

[![Inbound adapter VisitRestControllerV1](adapter-in/adapter-in-VisitRestControllerV1.plantuml.svg)](adapter-in/adapter-in-VisitRestControllerV1.plantuml.svg)

[PlantUML](adapter-in/adapter-in-VisitRestControllerV1.puml)

### Inbound adapter OwnerRestControllerV2

[![Inbound adapter OwnerRestControllerV2](adapter-in/adapter-in-OwnerRestControllerV2.plantuml.svg)](adapter-in/adapter-in-OwnerRestControllerV2.plantuml.svg)

[PlantUML](adapter-in/adapter-in-OwnerRestControllerV2.puml)

### Inbound adapter PetRestControllerV2

[![Inbound adapter PetRestControllerV2](adapter-in/adapter-in-PetRestControllerV2.plantuml.svg)](adapter-in/adapter-in-PetRestControllerV2.plantuml.svg)

[PlantUML](adapter-in/adapter-in-PetRestControllerV2.puml)

## Outbound adapters

### Outbound adapter overview

[![Outbound adapter overview](adapter-out/adapter-out-overview.plantuml.svg)](adapter-out/adapter-out-overview.plantuml.svg)

[PlantUML](adapter-out/adapter-out-overview.puml)

## Use cases

### Use case ClinicService

[![Use case ClinicService](use-cases/use-case-ClinicService.plantuml.svg)](use-cases/use-case-ClinicService.plantuml.svg)

[PlantUML](use-cases/use-case-ClinicService.puml)

### Use case UserService

[![Use case UserService](use-cases/use-case-UserService.plantuml.svg)](use-cases/use-case-UserService.plantuml.svg)

[PlantUML](use-cases/use-case-UserService.puml)
