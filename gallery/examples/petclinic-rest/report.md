# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 7 |
| ENTITY | 1 |
| REPOSITORY | 28 |
| APPLICATION_SERVICE | 4 |
| PRIMARY_ADAPTER | 10 |
| ERROR | 0 |
| WARNING | 15 |
| INFO | 0 |
| Source files | 87 |
| Lines of code (without blank lines) | 4964 |
| Largest classes (lines) | `org.springframework.samples.petclinic.service.ClinicServiceImpl` (226), `org.springframework.samples.petclinic.repository.jdbc.JdbcOwnerRepositoryImpl` (215), `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` (182), `org.springframework.samples.petclinic.repository.jdbc.JdbcPetRepositoryImpl` (177), `org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRepositoryImpl` (159) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.springframework.samples.petclinic.model.Owner` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Owner] |  |
| `org.springframework.samples.petclinic.model.Pet` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Pet] |  |
| `org.springframework.samples.petclinic.model.PetType` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.PetType] |  |
| `org.springframework.samples.petclinic.model.Role` | ENTITY |  | YAML_CLASS classes[model.Role] |  |
| `org.springframework.samples.petclinic.model.Specialty` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Specialty] |  |
| `org.springframework.samples.petclinic.model.User` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.User] |  |
| `org.springframework.samples.petclinic.model.Vet` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Vet] |  |
| `org.springframework.samples.petclinic.model.Visit` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Visit] |  |
| `org.springframework.samples.petclinic.repository.OwnerRepository` | REPOSITORY |  | YAML_CLASS classes[repository.OwnerRepository] |  |
| `org.springframework.samples.petclinic.repository.PetRepository` | REPOSITORY |  | YAML_CLASS classes[repository.PetRepository] |  |
| `org.springframework.samples.petclinic.repository.PetTypeRepository` | REPOSITORY |  | YAML_CLASS classes[repository.PetTypeRepository] |  |
| `org.springframework.samples.petclinic.repository.SpecialtyRepository` | REPOSITORY |  | YAML_CLASS classes[repository.SpecialtyRepository] |  |
| `org.springframework.samples.petclinic.repository.UserRepository` | REPOSITORY |  | YAML_CLASS classes[repository.UserRepository] |  |
| `org.springframework.samples.petclinic.repository.VetRepository` | REPOSITORY |  | YAML_CLASS classes[repository.VetRepository] |  |
| `org.springframework.samples.petclinic.repository.VisitRepository` | REPOSITORY |  | YAML_CLASS classes[repository.VisitRepository] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcOwnerRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcOwnerRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcPetRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcPetRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcPetTypeRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcPetTypeRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcSpecialtyRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcSpecialtyRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcUserRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcUserRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcVetRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcVetRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jdbc.JdbcVisitRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaOwnerRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaOwnerRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaPetRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaPetRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaPetTypeRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaPetTypeRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaSpecialtyRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaSpecialtyRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaUserRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaUserRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaVetRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaVetRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.jpa.JpaVisitRepositoryImpl` | REPOSITORY |  | YAML_CLASS classes[repository.jpa.JpaVisitRepositoryImpl] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataOwnerRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataOwnerRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataPetRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetTypeRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataPetTypeRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataSpecialtyRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataSpecialtyRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataUserRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataUserRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVetRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataVetRepository] |  |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVisitRepository` | REPOSITORY |  | YAML_CLASS classes[repository.springdatajpa.SpringDataVisitRepository] |  |
| `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.RootRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters-2 (priority 0) |  |
| `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters-2 (priority 0) |  |
| `org.springframework.samples.petclinic.service.ClinicService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.service.ClinicServiceImpl` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.service.UserService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.service.UserServiceImpl` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| ClinicService | WRITE |  | OwnerRestControllerV1, OwnerRestControllerV2, PetRestControllerV1, PetRestControllerV2, PetTypeRestControllerV1, SpecialtyRestControllerV1, VetRestControllerV1, VisitRestControllerV1 |  | Owner (W), Pet (W), PetType (W), Specialty (W), Vet (W), Visit (W) | table `owners` (W), table `pets` (W), table `specialties` (W), table `types` (W), table `vets` (W), table `visits` (W) |  |
| UserService | WRITE |  | UserRestControllerV1 |  | User (W) | table `users` (W) |  |

### Use cases per table

| Endpoint | Use cases |
|---|---|
| `owners` | ClinicService |
| `pets` | ClinicService |
| `specialties` | ClinicService |
| `types` | ClinicService |
| `users` | UserService |
| `vets` | ClinicService |
| `visits` | ClinicService |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.model.BaseEntity has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.model.NamedEntity has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.model.Person has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPet has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPetRowMapper has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPetVisitExtractor has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRowMapper has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.PetRepositoryOverride has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.PetTypeRepositoryOverride has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpecialtyRepositoryOverride has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetRepositoryImpl has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetTypeRepositoryImpl has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataSpecialtyRepositoryImpl has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVisitRepositoryImpl has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.VisitRepositoryOverride has no role. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/spring-petclinic/spring-petclinic-rest @ `3c1dadd3bcc6a1f2280382244d3681e6a23802a1`
- 87 source file(s) compiled, 0 skipped, 27 type(s) not available

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `OwnerDto` | `org.springframework.samples.petclinic.mapper.OwnerMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` |
| `OwnerFieldsDto` | `org.springframework.samples.petclinic.mapper.OwnerMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` |
| `OwnerPageDto` | `org.springframework.samples.petclinic.mapper.OwnerMapper`, `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2` |
| `OwnerV2Api` | `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2` |
| `OwnersApi` | `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` |
| `PetDto` | `org.springframework.samples.petclinic.mapper.PetMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1` |
| `PetFieldsDto` | `org.springframework.samples.petclinic.mapper.PetMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1` |
| `PetPageDto` | `org.springframework.samples.petclinic.mapper.PetMapper`, `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2` |
| `PetTypeDto` | `org.springframework.samples.petclinic.mapper.PetMapper`, `org.springframework.samples.petclinic.mapper.PetTypeMapper`, `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1` |
| `PetTypeFieldsDto` | `org.springframework.samples.petclinic.mapper.PetTypeMapper`, `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1` |
| `PetV2Api` | `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2` |
| `PetsApi` | `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1` |
| `PettypesApi` | `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1` |
| `RoleDto` | `org.springframework.samples.petclinic.mapper.UserMapper` |
| `SpecialtiesApi` | `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1` |
| `SpecialtyDto` | `org.springframework.samples.petclinic.mapper.SpecialtyMapper`, `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1` |
| `UserDto` | `org.springframework.samples.petclinic.mapper.UserMapper`, `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1` |
| `UsersApi` | `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1` |
| `ValidationMessageDto` | `org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice` |
| `VetDto` | `org.springframework.samples.petclinic.mapper.VetMapper`, `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1` |
| `VetFieldsDto` | `org.springframework.samples.petclinic.mapper.VetMapper` |
| `VetsApi` | `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1` |
| `VisitDto` | `org.springframework.samples.petclinic.mapper.VisitMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1` |
| `VisitFieldsDto` | `org.springframework.samples.petclinic.mapper.VisitMapper`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1` |
| `VisitsApi` | `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1` |
| `org.springframework.samples.petclinic.rest.api` | `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2`, `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2` |
| `org.springframework.samples.petclinic.rest.dto` | `org.springframework.samples.petclinic.mapper.OwnerMapper`, `org.springframework.samples.petclinic.mapper.PetMapper`, `org.springframework.samples.petclinic.mapper.PetTypeMapper`, `org.springframework.samples.petclinic.mapper.SpecialtyMapper`, `org.springframework.samples.petclinic.mapper.UserMapper`, `org.springframework.samples.petclinic.mapper.VetMapper`, `org.springframework.samples.petclinic.mapper.VisitMapper`, `org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice`, `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1`, `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2`, `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2` |

### Methods that could not be compiled (no calls)

- `org.springframework.samples.petclinic.mapper.OwnerMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.OwnerMapper#toOwnerPageDto`
- `org.springframework.samples.petclinic.mapper.PetMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.PetMapper#toPetPageDto`
- `org.springframework.samples.petclinic.mapper.PetTypeMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.SpecialtyMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.UserMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.VetMapper#<clinit>`
- `org.springframework.samples.petclinic.mapper.VisitMapper#<clinit>`
- `org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice#detailBuild`
- `org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice#handleMethodArgumentNotValidException`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#addOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#addPetToOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#addVisitToOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#deleteOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#getOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#getOwnersPet`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#listOwners`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#updateOwner`
- `org.springframework.samples.petclinic.rest.controller.v1.OwnerRestControllerV1#updateOwnersPet`
- `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1#deletePet`
- `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1#getPet`
- `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1#listPets`
- `org.springframework.samples.petclinic.rest.controller.v1.PetRestControllerV1#updatePet`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#addPetType`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#deletePetType`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#getPetType`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#listPetTypes`
- `org.springframework.samples.petclinic.rest.controller.v1.PetTypeRestControllerV1#updatePetType`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#addSpecialty`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#deleteSpecialty`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#getSpecialty`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#listSpecialties`
- `org.springframework.samples.petclinic.rest.controller.v1.SpecialtyRestControllerV1#updateSpecialty`
- `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.UserRestControllerV1#addUser`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#addVet`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#deleteVet`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#getVet`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#listVets`
- `org.springframework.samples.petclinic.rest.controller.v1.VetRestControllerV1#updateVet`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#<init>`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#addVisit`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#deleteVisit`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#getVisit`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#listVisits`
- `org.springframework.samples.petclinic.rest.controller.v1.VisitRestControllerV1#updateVisit`
- `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2#<init>`
- `org.springframework.samples.petclinic.rest.controller.v2.OwnerRestControllerV2#listOwnersPage`
- `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2#<init>`
- `org.springframework.samples.petclinic.rest.controller.v2.PetRestControllerV2#listPetsPage`

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `ClinicService`, `ClinicServiceImpl`, `UserService`, `UserServiceImpl` |
| `technicalPackages` | 4 | `config..`, `mapper..`, `security..`, `util..` |
| `nestedTypes` | 1 | `JdbcVisitRepositoryImpl.JdbcVisitRowMapperExt` |
