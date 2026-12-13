# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| ERROR | 0 |
| WARNING | 0 |
| INFO | 1 |
| Source files | 7 |
| Lines of code (without blank lines) | 243 |
| Largest classes (lines) | `de.codecentric.hc.gateway.security.SecurityConfig` (96), `de.codecentric.hc.gateway.filters.RewriteTrackPathWithUserId` (47), `de.codecentric.hc.gateway.filters.AddRequestHeaderUserId` (39), `de.codecentric.hc.gateway.security.ApplicationUser` (26), `de.codecentric.hc.gateway.security.GatewayAuthConfig` (17) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|

## Findings

| Severity | Category | Message |
|---|---|---|
| INFO | NO_ROLES_AT_ALL | DDDLENS-110 No type has a role; no diagram is rendered. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/codecentric/habitcentric @ `1695e6c1ec521019bf1d6e764cfc469a5260fdb0`
- 7 source file(s) compiled, 0 skipped, 4 type(s) not available

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AllArgsConstructor` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.SecurityConfig` |
| `Getter` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.GatewayAuthConfig` |
| `Setter` | `de.codecentric.hc.gateway.security.GatewayAuthConfig` |
| `lombok` | `de.codecentric.hc.gateway.security.ApplicationUser`, `de.codecentric.hc.gateway.security.GatewayAuthConfig`, `de.codecentric.hc.gateway.security.SecurityConfig` |

### Methods that could not be compiled (no calls)

- `de.codecentric.hc.gateway.security.ApplicationUser#<init>`
- `de.codecentric.hc.gateway.security.ApplicationUser.Role#<clinit>`
- `de.codecentric.hc.gateway.security.ApplicationUser.Username#<clinit>`
- `de.codecentric.hc.gateway.security.SecurityConfig#<init>`
- `de.codecentric.hc.gateway.security.SecurityConfig#commonConfig`
- `de.codecentric.hc.gateway.security.SecurityConfig#configureAuthorization`
- `de.codecentric.hc.gateway.security.SecurityConfig#passwordEncoder`
- `de.codecentric.hc.gateway.security.SecurityConfig#springSecurityFilterChain`
- `de.codecentric.hc.gateway.security.SecurityConfig#userAuthoritiesMapper`
- `de.codecentric.hc.gateway.security.SecurityConfig#userDetailsService`

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `technicalPackages` | 1 | `security..` |
