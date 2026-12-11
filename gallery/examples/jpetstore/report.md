# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| DOMAIN_SERVICE | 1 |
| ERROR | 0 |
| WARNING | 8 |
| INFO | 0 |
| Source files | 25 |
| Lines of code (without blank lines) | 3481 |
| Largest classes (lines) | `org.mybatis.jpetstore.domain.Order` (613), `org.mybatis.jpetstore.domain.Account` (366), `org.mybatis.jpetstore.domain.Item` (257), `org.mybatis.jpetstore.web.controllers.AccountController` (223), `org.mybatis.jpetstore.web.controllers.OrderController` (221) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.mybatis.jpetstore.domain.Cart` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal-application |  |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Account has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.CartItem has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Category has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Item has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.LineItem has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Order has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Product has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.domain.Sequence has no role. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/mybatis/jpetstore-6 @ `c3dbf6f56f6bb0730478b0f38e16ec6dfd204b23`
- 25 source file(s) compiled, 0 skipped, 0 type(s) not available

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 1 | `Cart` |
| `technicalPackages` | 1 | `mapper..` |
