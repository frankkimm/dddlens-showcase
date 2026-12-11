# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 3 |
| ENTITY | 3 |
| REPOSITORY | 3 |
| PRIMARY_ADAPTER | 6 |
| ERROR | 0 |
| WARNING | 3 |
| INFO | 0 |
| Source files | 30 |
| Lines of code (without blank lines) | 1644 |
| Largest classes (lines) | `org.springframework.samples.petclinic.owner.PetController` (175), `org.springframework.samples.petclinic.owner.Owner` (162), `org.springframework.samples.petclinic.owner.OwnerController` (161), `org.springframework.samples.petclinic.owner.VisitController` (98), `org.springframework.samples.petclinic.owner.Pet` (71) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.springframework.samples.petclinic.owner.Owner` | AGGREGATE_ROOT |  | YAML_CLASS classes[owner.Owner] |  |
| `org.springframework.samples.petclinic.owner.OwnerController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.owner.OwnerRepository` | REPOSITORY |  | YAML_CLASS classes[owner.OwnerRepository] |  |
| `org.springframework.samples.petclinic.owner.Pet` | ENTITY |  | YAML_CLASS classes[owner.Pet] |  |
| `org.springframework.samples.petclinic.owner.PetController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.owner.PetType` | AGGREGATE_ROOT |  | YAML_CLASS classes[owner.PetType] |  |
| `org.springframework.samples.petclinic.owner.PetTypeRepository` | REPOSITORY |  | YAML_CLASS classes[owner.PetTypeRepository] |  |
| `org.springframework.samples.petclinic.owner.Visit` | ENTITY |  | YAML_CLASS classes[owner.Visit] |  |
| `org.springframework.samples.petclinic.owner.VisitController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.system.CrashController` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters-2 (priority 0) |  |
| `org.springframework.samples.petclinic.system.WelcomeController` |  | PRIMARY_ADAPTER | YAML_RULE primary-adapters-2 (priority 0) |  |
| `org.springframework.samples.petclinic.vet.Specialty` | ENTITY |  | YAML_CLASS classes[vet.Specialty] |  |
| `org.springframework.samples.petclinic.vet.Vet` | AGGREGATE_ROOT |  | YAML_CLASS classes[vet.Vet] |  |
| `org.springframework.samples.petclinic.vet.VetController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:layered |  |
| `org.springframework.samples.petclinic.vet.VetRepository` | REPOSITORY |  | YAML_CLASS classes[vet.VetRepository] |  |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.owner.PetTypeFormatter has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.owner.PetValidator has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.springframework.samples.petclinic.vet.Vets has no role. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/spring-projects/spring-petclinic @ `500158f732419217507c7656904b8e6aa1bcc0d6`
- 30 source file(s) compiled, 0 skipped, 0 type(s) not available

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `OwnerController`, `PetController`, `VetController`, `VisitController` |
