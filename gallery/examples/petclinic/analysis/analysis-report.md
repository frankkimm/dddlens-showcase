# Analysis of petclinic

## Summary

| | |
|---|---|
| Application | petclinic 4.0.0-SNAPSHOT |
| dddlens | 0.3.0-SNAPSHOT |
| Status | complete |
| Profile | layered (determined) |
| Base package | `org.springframework.samples.petclinic` |
| Types in scope | 16 |
| with a role from the proposal | 13 |
| with a role from the code | 0 |
| without a role (open) | 3 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.81 | 0.81 | persistence entities (mandatory, fulfilled): 6 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 3 repositories |
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): 3 types in model.. with framework references<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |

Reason: Best score, at least 0.60 and 0.05 ahead of the next profile.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `primary-adapters` | `owner.. class *Controller` | PRIMARY_ADAPTER | 0 | 3: OwnerController, PetController, VisitController | high | ANNOTATION inbound interface; TYPE_KIND class |
| `primary-adapters-2` | `system.. class *Controller` | PRIMARY_ADAPTER | 0 | 2: CrashController, WelcomeController | high | ANNOTATION inbound interface; TYPE_KIND class |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `org.springframework.samples.petclinic.owner.Owner` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (OwnerRepository) |
| `org.springframework.samples.petclinic.owner.OwnerRepository` | REPOSITORY | `aggregate: Owner` | high | SIGNATURE stores (Owner); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.owner.Pet` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (Owner) |
| `org.springframework.samples.petclinic.owner.PetType` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (PetTypeRepository) |
| `org.springframework.samples.petclinic.owner.PetTypeRepository` | REPOSITORY | `aggregate: PetType` | high | SIGNATURE stores (PetType); NAME_SUFFIX Repository |
| `org.springframework.samples.petclinic.owner.Visit` | ENTITY | `identity: id` | high | ANNOTATION Entity; DEPENDENCY owned (Pet) |
| `org.springframework.samples.petclinic.vet.Specialty` | ENTITY | `identity: id` | low (uncertain) | ANNOTATION Entity |
| `org.springframework.samples.petclinic.vet.Vet` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (VetRepository) |
| `org.springframework.samples.petclinic.vet.VetController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound interface; TYPE_KIND class |
| `org.springframework.samples.petclinic.vet.VetRepository` | REPOSITORY | `aggregate: Vet` | high | SIGNATURE stores (Vet); NAME_SUFFIX Repository |

## Scope and adapters

- Scope: `owner..`, `vet..`
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role:
- `org.springframework.samples.petclinic.owner.PetTypeFormatter`
- `org.springframework.samples.petclinic.owner.PetValidator`
- `org.springframework.samples.petclinic.vet.Vets`

Findings of the self-check:
- WARNING DDDLENS-103 org.springframework.samples.petclinic.owner.PetTypeFormatter has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.owner.PetValidator has no role.
- WARNING DDDLENS-103 org.springframework.samples.petclinic.vet.Vets has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (16 of 16 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `OwnerController`, `PetController`, `VetController`, `VisitController` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/spring-projects/spring-petclinic @ `500158f732419217507c7656904b8e6aa1bcc0d6`
- 30 source file(s) compiled, 0 skipped, 0 type(s) not available
