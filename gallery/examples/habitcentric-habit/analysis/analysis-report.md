# Analysis of habitcentric-habit

## Summary

| | |
|---|---|
| Application | habitcentric-habit unspecified |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | layered (determined) |
| Base package | `de.codecentric.hc.habit` |
| Types in scope | 7 |
| with a role from the proposal | 7 |
| with a role from the code | 0 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.57 | 0.57 | persistence entities (mandatory, fulfilled): 1 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 1 repositories |
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): no domain package<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

none

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `de.codecentric.hc.habit.habits.Habit` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (HabitRepository) |
| `de.codecentric.hc.habit.habits.HabitController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound interface; TYPE_KIND class |
| `de.codecentric.hc.habit.habits.HabitRepository` | REPOSITORY | `aggregate: Habit` | high | SIGNATURE stores (Habit); NAME_SUFFIX Repository |

## Scope and adapters

- Scope: `habits..`
- Roles inherited by implementations: no
- Adapter section: `in.package: habits..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role: none

Findings of the self-check: none

## Deviations

Agreement with the existing configuration: 100.0 % (7 of 7 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 1 | `HabitController` |
| `nestedTypes` | 5 | `Habit.HabitCreated`, `Habit.HabitDeleted`, `Habit.ModificationRequest`, `Habit.Schedule`, `Habit.Schedule.Frequency` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/codecentric/habitcentric @ `1695e6c1ec521019bf1d6e764cfc469a5260fdb0`
- 11 source file(s) compiled, 0 skipped, 16 type(s) not available

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AllArgsConstructor` | `de.codecentric.hc.habit.habits.Habit` |
| `Builder` | `de.codecentric.hc.habit.habits.Habit` |
| `EqualsAndHashCode` | `de.codecentric.hc.habit.habits.Habit` |
| `Getter` | `de.codecentric.hc.habit.habits.Habit` |
| `Info` | `de.codecentric.hc.habit.api.doc.SwaggerConfig` |
| `NoArgsConstructor` | `de.codecentric.hc.habit.habits.Habit` |
| `OpenAPI` | `de.codecentric.hc.habit.api.doc.SwaggerConfig` |
| `Operation` | `de.codecentric.hc.habit.habits.HabitController` |
| `Parameter` | `de.codecentric.hc.habit.habits.HabitController` |
| `SecurityRequirement` | `de.codecentric.hc.habit.habits.HabitController` |
| `SecurityScheme` | `de.codecentric.hc.habit.api.doc.SwaggerConfig` |
| `Setter` | `de.codecentric.hc.habit.auth.UserIdArgumentResolver`, `de.codecentric.hc.habit.habits.Habit` |
| `Slf4j` | `de.codecentric.hc.habit.habits.HabitController` |
| `ToString` | `de.codecentric.hc.habit.habits.Habit` |
| `io.swagger` | `de.codecentric.hc.habit.api.doc.SwaggerConfig`, `de.codecentric.hc.habit.habits.HabitController` |
| `lombok` | `de.codecentric.hc.habit.auth.UserIdArgumentResolver`, `de.codecentric.hc.habit.habits.Habit`, `de.codecentric.hc.habit.habits.HabitController` |

### Methods that could not be compiled (no calls)

- `de.codecentric.hc.habit.api.doc.SwaggerConfig#apiInfo`
- `de.codecentric.hc.habit.habits.Habit#from`
- `de.codecentric.hc.habit.habits.HabitController#createHabit`
- `de.codecentric.hc.habit.habits.HabitController#handleDatabaseException`

### Dependencies that could not be resolved

- `"net.lbruun.springboot:preliquibase-spring-boot-starter:$versions.preliquibase" (dependency not readable from the Gradle build)`
- `"org.springdoc:springdoc-openapi-starter-webmvc-ui:$versions.springdoc" (dependency not readable from the Gradle build)`
