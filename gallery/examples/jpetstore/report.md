# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| DOMAIN_SERVICE | 1 |
| PRIMARY_ADAPTER | 5 |
| ERROR | 0 |
| WARNING | 9 |
| INFO | 0 |
| Source files | 25 |
| Lines of code (without blank lines) | 3481 |
| Largest classes (lines) | `org.mybatis.jpetstore.domain.Order` (613), `org.mybatis.jpetstore.domain.Account` (366), `org.mybatis.jpetstore.domain.Item` (257), `org.mybatis.jpetstore.web.controllers.AccountController` (223), `org.mybatis.jpetstore.web.controllers.OrderController` (221) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.mybatis.jpetstore.domain.Cart` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal-application |  |
| `org.mybatis.jpetstore.web.controllers.AccountController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  |
| `org.mybatis.jpetstore.web.controllers.CartController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  |
| `org.mybatis.jpetstore.web.controllers.CatalogController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  |
| `org.mybatis.jpetstore.web.controllers.OrderController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  |
| `org.mybatis.jpetstore.web.controllers.RootController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  |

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
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 org.mybatis.jpetstore.web.configuration.StaxFactoryInitializationListener has no role. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/mybatis/jpetstore-6 @ `c3dbf6f56f6bb0730478b0f38e16ec6dfd204b23`
- 25 source file(s) compiled, 0 skipped, 0 type(s) not available

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 6 | `AccountController`, `Cart`, `CartController`, `CatalogController`, `OrderController` |
| `technicalPackages` | 1 | `mapper..` |
| `nestedTypes` | 1 | `AccountController.AccountSession` |
