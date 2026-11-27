# Public examples

Public DDD and hexagonal repositories, fetched by dddlens at the commit named here and documented from their sources without a build, with the configuration dddlens proposed (dddlens 0.1.0, commit `11c0e29712d0` of dddlens).
Applications with an open licence link to their diagrams and reports.

| Application | Set | Repository | Commit | Profile (expected) | Types in scope | With role | Expected roles | Interfaces | Channels | Database | Contexts | Expected system | Use cases | Expected use cases | Time | Status |
|---|---|---|---|---|---:|---:|---|---:|---:|---|---|---|---:|---|---:|---|
| [dddsample](dddsample/index.html) | core | <https://github.com/citerus/dddsample-core> | `d8b896254ed4` | layered (layered) | 40 | 82.5 % | ok | 4 (+0 used) | 4 | jpa, spring-data | - | ok | 3 | ok | 22 s | documented |
| [cargotracker](cargotracker/index.html) | core | <https://github.com/eclipse-ee4j/cargotracker> | `4d26b8fd59a7` | layered (layered) | 49 | 69.4 % | ok | 2 (+1 used) | 9 | jpa | - | ok | 8 | ok | 15 s | documented |
| [library](library/index.html) | core | <https://github.com/ddd-by-examples/library> | `5225ff7a0f0c` | hexagonal (hexagonal) | 72 | 58.3 % | Patron is [DOMAIN_SERVICE], not AGGREGATE_ROOT; Book (2 types) | 1 (+0 used) | 0 | spring-data | - | contexts [], expected [catalogue, lending] | 3 | PlacingOnHold does not reach Patron | 12 s | documented |
| hexagonal-shop | core | <https://github.com/SvenWoltmann/hexagonal-architecture-java> | `67772bda4ce5` | hexagonal (hexagonal) | 16 | 93.8 % | ok | 4 (+0 used) | 0 | jpa | - | ok | 4 | ok | 11 s | documented |
| [petclinic](petclinic/index.html) | core | <https://github.com/spring-projects/spring-petclinic> | `500158f73241` | layered (layered) | 16 | 81.3 % | ok | 6 (+0 used) | 0 | jpa, spring-data | - | ok | 0 | ok | 4 s | documented |
| [jmolecules-jpa](jmolecules-jpa/index.html) | core | <https://github.com/xmolecules/jmolecules-examples> | `54035665cb14` | hexagonal | 13 | 100.0 % | ok | 0 (+0 used) | 0 | - | - | ok | 0 | no view of CustomerManagement | 5 s | documented |
| [jpetstore](jpetstore/index.html) | extension | <https://github.com/mybatis/jpetstore-6> | `c3dbf6f56f6b` | hexagonal-application | 9 | 11.1 % | ok | 5 (+0 used) | 0 | mybatis | - | ok | 0 | no view of OrderService | 1 s | documented |
| restbucks | extension | <https://github.com/odrotbohm/spring-restbucks> | `ad97ad03c367` | hexagonal | 41 | 65.9 % | ok | 2 (+0 used) | 0 | spring-data | order, payment | contexts [order, payment], expected [] | 0 | no view of PaymentService | 10 s | documented |
| ddd-leaven | extension | <https://github.com/BottegaIT/ddd-leaven-v2> | `a1a0cf597e43` | layered | 61 | 67.2 % | ok | 1 (+0 used) | 0 | jpa | crm, sales, shipping, system | contexts [crm, sales, shipping, system], expected [crm, sales, shipping] | 1 | ok | 11 s | documented |
| [ecommerce](ecommerce/index.html) | extension | <https://github.com/ttulka/ddd-example-ecommerce> | `b48268eacfb2` | hexagonal-application | 56 | 10.7 % | ok | 6 (+0 used) | 0 | - | billing, portal, shipping, warehouse | contexts [billing, portal, shipping, warehouse], expected [billing, sales, shipping, warehouse] | 0 | no view of PlaceOrder | 9 s | documented |
| ecommerce-modulith | extension | <https://github.com/ttulka/ddd-example-ecommerce/tree/modulith> | `c540601bb5cd` | hexagonal | 64 | 35.9 % | ok | 6 (+0 used) | 0 | - | cart, catalog, common, delivery, dispatching, order, payment, portal, warehouse | ok | 0 | ok | 16 s | documented |
