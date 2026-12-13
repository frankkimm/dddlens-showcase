# Analysis of habitcentric-track

## Summary

| | |
|---|---|
| Application | habitcentric-track unspecified |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | layered (determined) |
| Base package | `de.codecentric.habitcentric.track` |
| Types in scope | 7 |
| with a role from the proposal | 6 |
| with a role from the code | 0 |
| without a role (open) | 1 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| layered | 0.50 | 0.50 | persistence entities (mandatory, fulfilled): 1 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, fulfilled): 1 repositories |
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): no domain package<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

none

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `de.codecentric.habitcentric.track.habit.HabitTracking` | AGGREGATE_ROOT | `identity: id` | high | ANNOTATION Entity; SIGNATURE stored by (HabitTrackingRepository) |
| `de.codecentric.habitcentric.track.habit.HabitTracking$Id` | IDENTITY |  | high | ANNOTATION Embeddable; SIGNATURE embedded id; SIGNATURE embedded in (HabitTracking) |
| `de.codecentric.habitcentric.track.habit.HabitTrackingController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound interface; TYPE_KIND class |
| `de.codecentric.habitcentric.track.habit.HabitTrackingRepository` | REPOSITORY | `aggregate: HabitTracking` | high | SIGNATURE stores (HabitTracking); NAME_SUFFIX Repository |

## Scope and adapters

- Scope: `habit..`
- Roles inherited by implementations: no
- Adapter section: `in.package: habit..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: fewer than two packages below the base package with layer packages of their own

## Open

Types without a role:
- `de.codecentric.habitcentric.track.habit.validation.ConstraintViolationExceptionHandler`

Findings of the self-check:
- WARNING DDDLENS-103 de.codecentric.habitcentric.track.habit.validation.ConstraintViolationExceptionHandler has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (8 of 8 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 1 | `HabitTrackingController` |
| `technicalPackages` | 1 | `error..` |
| `nestedTypes` | 2 | `HabitTracking.DateTracked`, `HabitTracking.DateUntracked` |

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
- 19 source file(s) compiled, 0 skipped, 8 type(s) not available

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AllArgsConstructor` | `de.codecentric.habitcentric.track.auth.AuthError`, `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking`, `de.codecentric.habitcentric.track.habit.HabitTrackingError` |
| `Builder` | `de.codecentric.habitcentric.track.error.ApiErrorResponse` |
| `EqualsAndHashCode` | `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking` |
| `Getter` | `de.codecentric.habitcentric.track.auth.AuthError`, `de.codecentric.habitcentric.track.error.ApiErrorException`, `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking`, `de.codecentric.habitcentric.track.habit.HabitTrackingError` |
| `NoArgsConstructor` | `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking` |
| `Setter` | `de.codecentric.habitcentric.track.auth.UserIdArgumentResolver`, `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking` |
| `ToString` | `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking` |
| `lombok` | `de.codecentric.habitcentric.track.auth.AuthError`, `de.codecentric.habitcentric.track.auth.UserIdArgumentResolver`, `de.codecentric.habitcentric.track.error.ApiErrorException`, `de.codecentric.habitcentric.track.error.ApiErrorResponse`, `de.codecentric.habitcentric.track.habit.HabitTracking`, `de.codecentric.habitcentric.track.habit.HabitTrackingError` |

### Methods that could not be compiled (no calls)

- `de.codecentric.habitcentric.track.auth.AuthError#<init>`
- `de.codecentric.habitcentric.track.auth.AuthError#getCode`
- `de.codecentric.habitcentric.track.auth.AuthError#getDetailTemplate`
- `de.codecentric.habitcentric.track.auth.AuthError#getStatusCode`
- `de.codecentric.habitcentric.track.auth.AuthError#getTitle`
- `de.codecentric.habitcentric.track.error.ApiErrorExceptionHandler#handle`
- `de.codecentric.habitcentric.track.error.ApiErrorExceptionHandler#toResponse`
- `de.codecentric.habitcentric.track.error.ApiErrorExceptionHandler#toResponseError`
- `de.codecentric.habitcentric.track.error.ApiErrorResponse.Error#<init>`
- `de.codecentric.habitcentric.track.habit.HabitTracking#from`
- `de.codecentric.habitcentric.track.habit.HabitTrackingError#<init>`
- `de.codecentric.habitcentric.track.habit.HabitTrackingError#getCode`
- `de.codecentric.habitcentric.track.habit.HabitTrackingError#getDetailTemplate`
- `de.codecentric.habitcentric.track.habit.HabitTrackingError#getStatusCode`
- `de.codecentric.habitcentric.track.habit.HabitTrackingError#getTitle`
- `de.codecentric.habitcentric.track.habit.validation.ConstraintViolationExceptionHandler#handle`
