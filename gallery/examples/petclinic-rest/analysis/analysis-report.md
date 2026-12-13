# Analysis of petclinic-rest

## Summary

| | |
|---|---|
| Application | petclinic-rest 4.0.2 |
| dddlens | 0.3.0-SNAPSHOT |
| Status | complete |
| Profile | layered (determined) |
| Base package | `org.springframework.samples.petclinic` |
| Types in scope | 56 |
| with a role from the proposal | 41 |
| with a role from the code | 0 |
| without a role (open) | 15 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.71 | 0.71 | persistence entities (mandatory, fulfilled): 8 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 28 repositories |
| hexagonal-application | 0.09 | 0.27 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |
| hexagonal | 0.00 | 0.27 | framework-free domain (mandatory, not fulfilled): 11 types in model.. with framework references<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |

Reason: Best score, at least 0.60 and 0.05 ahead of the next profile.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `application-services` | `service..` | APPLICATION_SERVICE | 0 | 4: ClinicService, ClinicServiceImpl, UserService, UserServiceImpl | high |  |
| `primary-adapters` | `rest.controller.v1.. class` | PRIMARY_ADAPTER | 0 | 8: OwnerRestControllerV1, PetRestControllerV1, PetTypeRestControllerV1, RootRestControllerV1, SpecialtyRestControllerV1, UserRestControllerV1, VetRestControllerV1, VisitRestControllerV1 | high | ANNOTATION inbound interface; TYPE_KIND class |
| `primary-adapters-2` | `rest.controller.v2.. class` | PRIMARY_ADAPTER | 0 | 2: OwnerRestControllerV2, PetRestControllerV2 | high | ANNOTATION inbound interface; TYPE_KIND class |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `org.springframework.samples.petclinic.model.Owner` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (OwnerRepository) |
| `org.springframework.samples.petclinic.model.Pet` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (PetRepository) |
| `org.springframework.samples.petclinic.model.PetType` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (PetTypeRepository) |
| `org.springframework.samples.petclinic.model.Role` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (User) |
| `org.springframework.samples.petclinic.model.Specialty` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (SpecialtyRepository) |
| `org.springframework.samples.petclinic.model.User` | AGGREGATE_ROOT | `identity: username` | high | ANNOTATION Entity; SIGNATURE stored by (UserRepository) |
| `org.springframework.samples.petclinic.model.Vet` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (VetRepository) |
| `org.springframework.samples.petclinic.model.Visit` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (VisitRepository) |
| `org.springframework.samples.petclinic.repository.OwnerRepository` | REPOSITORY | `aggregate: Owner` | high | SIGNATURE stores (Owner); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.PetRepository` | REPOSITORY | `aggregate: Pet` | high | SIGNATURE stores (Pet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.PetTypeRepository` | REPOSITORY | `aggregate: PetType` | high | SIGNATURE stores (PetType); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.SpecialtyRepository` | REPOSITORY | `aggregate: Specialty` | high | SIGNATURE stores (Specialty); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.UserRepository` | REPOSITORY | `aggregate: User` | high | SIGNATURE stores (User); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.VetRepository` | REPOSITORY | `aggregate: Vet` | high | SIGNATURE stores (Vet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.VisitRepository` | REPOSITORY | `aggregate: Visit` | high | SIGNATURE stores (Visit); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcOwnerRepositoryImpl` | REPOSITORY | `aggregate: Owner` | high | SIGNATURE stores (Owner); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcPetRepositoryImpl` | REPOSITORY | `aggregate: Pet` | high | SIGNATURE stores (Pet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcPetTypeRepositoryImpl` | REPOSITORY | `aggregate: PetType` | high | SIGNATURE stores (PetType); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcSpecialtyRepositoryImpl` | REPOSITORY | `aggregate: Specialty` | high | SIGNATURE stores (Specialty); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcUserRepositoryImpl` | REPOSITORY | `aggregate: User` | high | SIGNATURE stores (User); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcVetRepositoryImpl` | REPOSITORY | `aggregate: Vet` | high | SIGNATURE stores (Vet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRepositoryImpl` | REPOSITORY | `aggregate: Visit` | high | SIGNATURE stores (Visit); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaOwnerRepositoryImpl` | REPOSITORY | `aggregate: Owner` | high | SIGNATURE stores (Owner); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaPetRepositoryImpl` | REPOSITORY | `aggregate: Pet` | high | SIGNATURE stores (Pet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaPetTypeRepositoryImpl` | REPOSITORY | `aggregate: PetType` | high | SIGNATURE stores (PetType); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaSpecialtyRepositoryImpl` | REPOSITORY | `aggregate: Specialty` | high | SIGNATURE stores (Specialty); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaUserRepositoryImpl` | REPOSITORY | `aggregate: User` | high | SIGNATURE stores (User); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaVetRepositoryImpl` | REPOSITORY | `aggregate: Vet` | high | SIGNATURE stores (Vet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.jpa.JpaVisitRepositoryImpl` | REPOSITORY | `aggregate: Visit` | high | SIGNATURE stores (Visit); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataOwnerRepository` | REPOSITORY | `aggregate: Owner` | high | SIGNATURE stores (Owner); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetRepository` | REPOSITORY | `aggregate: Pet` | high | SIGNATURE stores (Pet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetTypeRepository` | REPOSITORY | `aggregate: PetType` | high | SIGNATURE stores (PetType); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataSpecialtyRepository` | REPOSITORY | `aggregate: Specialty` | high | SIGNATURE stores (Specialty); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataUserRepository` | REPOSITORY | `aggregate: User` | high | SIGNATURE stores (User); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVetRepository` | REPOSITORY | `aggregate: Vet` | high | SIGNATURE stores (Vet); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVisitRepository` | REPOSITORY | `aggregate: Visit` | high | SIGNATURE stores (Visit); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.rest.controller.BindingErrorsResponse` | IGNORE |  | medium | NAME_SUFFIX Response; TYPE_KIND class |

## Scope and adapters

- Scope: `model..`, `repository..`, `service..`
- Roles inherited by implementations: no
- Adapter section: `in.package: rest.controller..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role:
- `org.springframework.samples.petclinic.model.BaseEntity`
- `org.springframework.samples.petclinic.model.NamedEntity`
- `org.springframework.samples.petclinic.model.Person`
- `org.springframework.samples.petclinic.repository.jdbc.JdbcPet`
- `org.springframework.samples.petclinic.repository.jdbc.JdbcPetRowMapper`
- `org.springframework.samples.petclinic.repository.jdbc.JdbcPetVisitExtractor`
- `org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRowMapper`
- `org.springframework.samples.petclinic.repository.springdatajpa.PetRepositoryOverride`
- `org.springframework.samples.petclinic.repository.springdatajpa.PetTypeRepositoryOverride`
- `org.springframework.samples.petclinic.repository.springdatajpa.SpecialtyRepositoryOverride`
- `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetRepositoryImpl`
- `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetTypeRepositoryImpl`
- `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataSpecialtyRepositoryImpl`
- `org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVisitRepositoryImpl`
- `org.springframework.samples.petclinic.repository.springdatajpa.VisitRepositoryOverride`

Findings of the self-check:
- WARNING DDDLENS-103 org.springframework.samples.petclinic.model.BaseEntity has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.model.NamedEntity has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.model.Person has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPet has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPetRowMapper has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcPetVisitExtractor has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.jdbc.JdbcVisitRowMapper has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.PetRepositoryOverride has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.PetTypeRepositoryOverride has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpecialtyRepositoryOverride has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetRepositoryImpl has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataPetTypeRepositoryImpl has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataSpecialtyRepositoryImpl has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.SpringDataVisitRepositoryImpl has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.repository.springdatajpa.VisitRepositoryOverride has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (56 of 56 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `ClinicService`, `ClinicServiceImpl`, `UserService`, `UserServiceImpl` |
| `technicalPackages` | 4 | `config..`, `mapper..`, `security..`, `util..` |
| `nestedTypes` | 1 | `JdbcVisitRepositoryImpl.JdbcVisitRowMapperExt` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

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
