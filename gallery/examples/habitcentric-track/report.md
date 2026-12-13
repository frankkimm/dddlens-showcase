# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 1 |
| IDENTITY | 1 |
| REPOSITORY | 1 |
| PRIMARY_ADAPTER | 1 |
| ERROR | 0 |
| WARNING | 1 |
| INFO | 0 |
| Source files | 19 |
| Lines of code (without blank lines) | 614 |
| Largest classes (lines) | `de.codecentric.habitcentric.track.habit.HabitTracking` (103), `de.codecentric.habitcentric.track.habit.HabitTrackingController` (65), `de.codecentric.habitcentric.track.auth.UserIdArgumentResolver` (54), `de.codecentric.habitcentric.track.auth.InsecureJwtDecoder` (50), `de.codecentric.habitcentric.track.error.ApiErrorResponse` (49) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `de.codecentric.habitcentric.track.habit.HabitTracking` | AGGREGATE_ROOT |  | YAML_CLASS classes[habit.HabitTracking] |  |
| `de.codecentric.habitcentric.track.habit.HabitTracking$Id` | IDENTITY |  | YAML_CLASS classes[habit.HabitTracking.Id] |  |
| `de.codecentric.habitcentric.track.habit.HabitTrackingController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:layered |  |
| `de.codecentric.habitcentric.track.habit.HabitTrackingRepository` | REPOSITORY |  | YAML_CLASS classes[habit.HabitTrackingRepository] |  |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 de.codecentric.habitcentric.track.habit.validation.ConstraintViolationExceptionHandler has no role. |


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

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 1 | `HabitTrackingController` |
| `technicalPackages` | 1 | `error..` |
| `nestedTypes` | 2 | `HabitTracking.DateTracked`, `HabitTracking.DateUntracked` |
