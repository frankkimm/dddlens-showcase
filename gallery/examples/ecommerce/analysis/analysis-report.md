# Analysis of ecommerce

## Summary

| | |
|---|---|
| Application | ecommerce 1.0-SNAPSHOT |
| dddlens | 0.4.0 |
| Status | partial |
| Profile | hexagonal-application (determined) |
| Base package | `com.ttulka.ecommerce` |
| Types in scope | 65 |
| with a role from the proposal | 20 |
| with a role from the code | 0 |
| without a role (open) | 45 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal-application | 0.02 | 0.05 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |
| hexagonal | 0.00 | 0.05 | framework-free domain (mandatory, fulfilled): 6 types in billing.., sales.., shipping.., warehouse.. without framework references<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| layered | 0.00 | 0.08 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, not fulfilled): a framework-free domain package exists<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `events` | `shipping.. class extends DomainEvent` | DOMAIN_EVENT | 0 | 2: DeliveryPrepared, DeliveryDispatched | high | SUPERTYPE own marker (DomainEvent); TYPE_KIND class |
| `events-2` | `warehouse.. class extends DomainEvent` | DOMAIN_EVENT | 0 | 2: GoodsFetched, GoodsMissed | high | SUPERTYPE own marker (DomainEvent); TYPE_KIND class; PACKAGE warehouse.. |
| `primary-adapters` | `portal.web.. class *Controller` | PRIMARY_ADAPTER | 0 | 3: CartController, CatalogController, OrderController | high | ANNOTATION inbound annotation outside the adapter packages; PACKAGE portal.web.. |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `com.ttulka.ecommerce.billing.payment.PaymentCollected` | DOMAIN_EVENT |  | high | SUPERTYPE own marker (DomainEvent); TYPE_KIND class; PACKAGE billing.payment.. |
| `com.ttulka.ecommerce.billing.payment.rest.PaymentController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound annotation outside the adapter packages; PACKAGE billing.payment.rest.. |
| `com.ttulka.ecommerce.sales.order.OrderPlaced` | DOMAIN_EVENT |  | high | SUPERTYPE own marker (DomainEvent); TYPE_KIND class; PACKAGE sales.order.. |
| `com.ttulka.ecommerce.shipping.delivery.rest.DeliveryController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound annotation outside the adapter packages; PACKAGE shipping.delivery.rest.. |
| `com.ttulka.ecommerce.warehouse.rest.WarehouseController` | PRIMARY_ADAPTER |  | high | ANNOTATION inbound annotation outside the adapter packages; PACKAGE warehouse.rest.. |

## Scope and adapters

- Scope: `billing..`, `portal..`, `sales..`, `shipping..`, `warehouse..`
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages:

| Pattern | Types | Confidence | Reason |
|---|---|---|---|
| `billing.payment.jdbc..` | 5 | low (uncertain) | no type with a role |
| `sales.cart..` | 11 | low (uncertain) | no type with a role |
| `sales.catalog..` | 23 | low (uncertain) | no type with a role |
| `sales.order.jdbc..` | 5 | low (uncertain) | no type with a role |
| `shipping.delivery.jdbc..` | 7 | low (uncertain) | no type with a role |
| `shipping.dispatching.jdbc..` | 3 | low (uncertain) | no type with a role |
| `warehouse.jdbc..` | 3 | low (uncertain) | no type with a role |

## Partitioning

| Bounded context | Pattern | Reason |
|---|---|---|
| billing | `billing..` | own layer packages: rest |
| portal | `portal..` | own layer packages: web |
| shipping | `shipping..` | own layer packages: rest |
| warehouse | `warehouse..` | own layer packages: rest |

the configuration declares its parts (billing, portal, shipping, warehouse); they stay

## Open

Types without a role:
- `com.ttulka.ecommerce.billing.payment.CollectPayment`
- `com.ttulka.ecommerce.billing.payment.FindPayments`
- `com.ttulka.ecommerce.billing.payment.Payment`
- `com.ttulka.ecommerce.billing.payment.PaymentId`
- `com.ttulka.ecommerce.billing.payment.Payments`
- `com.ttulka.ecommerce.billing.payment.ReferenceId`
- `com.ttulka.ecommerce.billing.payment.listeners.OrderPlacedListener`
- `com.ttulka.ecommerce.portal.PlaceOrderFromCart`
- `com.ttulka.ecommerce.portal.PortalConfig`
- `com.ttulka.ecommerce.portal.PrepareOrderDelivery`
- `com.ttulka.ecommerce.portal.web.CartIdFromCookies`
- `com.ttulka.ecommerce.portal.web.PortalWebConfig`
- `com.ttulka.ecommerce.sales.order.FindOrders`
- `com.ttulka.ecommerce.sales.order.Order`
- `com.ttulka.ecommerce.sales.order.OrderId`
- `com.ttulka.ecommerce.sales.order.PlaceOrder`
- `com.ttulka.ecommerce.sales.order.PlaceableOrder`
- `com.ttulka.ecommerce.sales.order.item.OrderItem`
- `com.ttulka.ecommerce.sales.order.item.ProductId`
- `com.ttulka.ecommerce.shipping.delivery.Address`
- `com.ttulka.ecommerce.shipping.delivery.Delivery`
- `com.ttulka.ecommerce.shipping.delivery.DeliveryId`
- `com.ttulka.ecommerce.shipping.delivery.DeliveryInfo`
- `com.ttulka.ecommerce.shipping.delivery.DeliveryInfos`
- `com.ttulka.ecommerce.shipping.delivery.DispatchDelivery`
- `com.ttulka.ecommerce.shipping.delivery.FindDeliveries`
- `com.ttulka.ecommerce.shipping.delivery.OrderId`
- `com.ttulka.ecommerce.shipping.delivery.Person`
- `com.ttulka.ecommerce.shipping.delivery.Place`
- `com.ttulka.ecommerce.shipping.delivery.PrepareDelivery`
- `com.ttulka.ecommerce.shipping.delivery.listeners.DeliveryDispatchedListener`
- `com.ttulka.ecommerce.shipping.dispatching.Dispatching`
- `com.ttulka.ecommerce.shipping.dispatching.DispatchingSaga`
- `com.ttulka.ecommerce.shipping.dispatching.OrderId`
- `com.ttulka.ecommerce.shipping.dispatching.listeners.DispatchingListeners`
- `com.ttulka.ecommerce.warehouse.Amount`
- `com.ttulka.ecommerce.warehouse.FetchGoods`
- `com.ttulka.ecommerce.warehouse.InStock`
- `com.ttulka.ecommerce.warehouse.OrderId`
- `com.ttulka.ecommerce.warehouse.ProductId`
- `com.ttulka.ecommerce.warehouse.RemoveFetchedGoods`
- `com.ttulka.ecommerce.warehouse.ToFetch`
- `com.ttulka.ecommerce.warehouse.Warehouse`
- `com.ttulka.ecommerce.warehouse.listeners.DeliveryDispatchedListener`
- `com.ttulka.ecommerce.warehouse.listeners.OrderPlacedListener`

Findings of the self-check:
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.CollectPayment has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.FindPayments has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.Payment has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.PaymentId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.Payments has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.ReferenceId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.billing.payment.listeners.OrderPlacedListener has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.portal.PlaceOrderFromCart has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.portal.PortalConfig has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.portal.PrepareOrderDelivery has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.portal.web.CartIdFromCookies has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.portal.web.PortalWebConfig has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.FindOrders has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.Order has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.OrderId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.PlaceOrder has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.PlaceableOrder has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.item.OrderItem has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.sales.order.item.ProductId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Address has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Delivery has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryInfo has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryInfos has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DispatchDelivery has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.FindDeliveries has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.OrderId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Person has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Place has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.PrepareDelivery has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.listeners.DeliveryDispatchedListener has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.Dispatching has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.DispatchingSaga has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.OrderId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.listeners.DispatchingListeners has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.Amount has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.FetchGoods has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.InStock has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.OrderId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.ProductId has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.RemoveFetchedGoods has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.ToFetch has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.Warehouse has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.listeners.DeliveryDispatchedListener has no role.
- WARNING DDDLENS-103 com.ttulka.ecommerce.warehouse.listeners.OrderPlacedListener has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (123 of 123 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 12 | `CartController`, `CatalogController`, `DeliveryController`, `DeliveryDispatched`, `DeliveryPrepared` |
| `nestedTypes` | 9 | `Delivery.DeliveryAlreadyDispatchedException`, `Delivery.DeliveryAlreadyPreparedException`, `Order.OrderHasNoItemsException`, `Payment.PaymentAlreadyCollectedException`, `Payment.PaymentAlreadyRequestedException` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/ttulka/ddd-example-ecommerce @ `b48268eacfb2940d4d1237cfae09acea3bcc779e`
- 120 source file(s) compiled, 0 skipped, 0 type(s) not available
- Lombok 1.18.30: generated members through its agent

### Methods that could not be compiled (no calls)

- `com.ttulka.ecommerce.shipping.delivery.jdbc.FindDeliveriesJdbc#toDelivery`
