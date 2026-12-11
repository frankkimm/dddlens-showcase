# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 2 |
| ENTITY | 2 |
| VALUE_OBJECT | 1 |
| IDENTITY | 4 |
| DOMAIN_EVENT | 1 |
| REPOSITORY | 2 |
| DOMAIN_SERVICE | 1 |
| ERROR | 0 |
| WARNING | 0 |
| INFO | 0 |
| Source files | 8 |
| Lines of code (without blank lines) | 261 |
| Largest classes (lines) | `org.jmolecules.examples.jpa.customer.Customer` (43), `org.jmolecules.examples.jpa.order.Order` (42), `org.jmolecules.examples.jpa.order.LineItem` (36), `org.jmolecules.examples.jpa.customer.Address` (32), `org.jmolecules.examples.jpa.customer.CustomerManagement` (31) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `org.jmolecules.examples.jpa.customer.Address` | ENTITY |  | JMOLECULES Entity |  |
| `org.jmolecules.examples.jpa.customer.Address$AddressId` | IDENTITY |  | JMOLECULES Identifier |  |
| `org.jmolecules.examples.jpa.customer.Customer` | AGGREGATE_ROOT |  | JMOLECULES AggregateRoot |  |
| `org.jmolecules.examples.jpa.customer.Customer$CustomerId` | IDENTITY |  | JMOLECULES Identifier |  |
| `org.jmolecules.examples.jpa.customer.Customer$Name` | VALUE_OBJECT |  | JMOLECULES ValueObject |  |
| `org.jmolecules.examples.jpa.customer.CustomerManagement` | DOMAIN_SERVICE |  | JMOLECULES @Service |  |
| `org.jmolecules.examples.jpa.customer.CustomerManagement$SampleEvent` | DOMAIN_EVENT |  | JMOLECULES DomainEvent |  |
| `org.jmolecules.examples.jpa.customer.Customers` | REPOSITORY |  | JMOLECULES Repository |  |
| `org.jmolecules.examples.jpa.order.LineItem` | ENTITY |  | JMOLECULES Entity |  |
| `org.jmolecules.examples.jpa.order.LineItem$LineItemId` | IDENTITY |  | JMOLECULES Identifier |  |
| `org.jmolecules.examples.jpa.order.Order` | AGGREGATE_ROOT |  | JMOLECULES AggregateRoot |  |
| `org.jmolecules.examples.jpa.order.Order$OrderId` | IDENTITY |  | JMOLECULES Identifier |  |
| `org.jmolecules.examples.jpa.order.Orders` | REPOSITORY |  | JMOLECULES Repository |  |

## Findings

none


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/xmolecules/jmolecules-examples @ `54035665cb14df6619c2a6dc9ef56a68889f7973`
- 8 source file(s) compiled, 0 skipped, 0 type(s) not available
- Lombok 1.18.34: generated members through its agent
