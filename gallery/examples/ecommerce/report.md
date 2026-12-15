# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| DOMAIN_EVENT | 6 |
| PRIMARY_ADAPTER | 6 |
| ERROR | 0 |
| WARNING | 47 |
| INFO | 6 |
| Source files | 120 |
| Lines of code (without blank lines) | 3328 |
| Largest classes (lines) | `com.ttulka.ecommerce.billing.payment.jdbc.PaymentJdbc` (89), `com.ttulka.ecommerce.sales.cart.jdbc.CartJdbc` (85), `com.ttulka.ecommerce.sales.order.jdbc.OrderJdbc` (78), `com.ttulka.ecommerce.shipping.delivery.jdbc.DeliveryJdbc` (77), `com.ttulka.ecommerce.portal.web.OrderController` (73) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled | Bounded context |
|---|---|---|---|---|---|
| `com.ttulka.ecommerce.billing.payment.PaymentCollected` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | billing (package com.ttulka.ecommerce.billing..) |
| `com.ttulka.ecommerce.billing.payment.rest.PaymentController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.portal.web.CartController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.portal.web.CatalogController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.portal.web.OrderController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.sales.order.OrderPlaced` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.shipping.delivery.DeliveryPrepared` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | shipping (package com.ttulka.ecommerce.shipping..) |
| `com.ttulka.ecommerce.shipping.delivery.rest.DeliveryController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |
| `com.ttulka.ecommerce.shipping.dispatching.DeliveryDispatched` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | shipping (package com.ttulka.ecommerce.shipping..) |
| `com.ttulka.ecommerce.warehouse.GoodsFetched` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | warehouse (package com.ttulka.ecommerce.warehouse..) |
| `com.ttulka.ecommerce.warehouse.GoodsMissed` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal-application |  | warehouse (package com.ttulka.ecommerce.warehouse..) |
| `com.ttulka.ecommerce.warehouse.rest.WarehouseController` |  | PRIMARY_ADAPTER | CONVENTION profileRules:hexagonal-application |  | – |

## Bounded contexts

### billing

- Aggregates: –
- Use cases: –
- 1 type(s)

### portal

- Aggregates: –
- Use cases: –
- 0 type(s)

### shipping

- Aggregates: –
- Use cases: –
- 2 type(s)

### warehouse

- Aggregates: –
- Use cases: –
- 2 type(s)

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.CollectPayment has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.FindPayments has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.Payment has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.PaymentId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.Payments has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.ReferenceId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.billing.payment.listeners.OrderPlacedListener has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.portal.PlaceOrderFromCart has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.portal.PortalConfig has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.portal.PrepareOrderDelivery has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.portal.web.CartIdFromCookies has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.portal.web.PortalWebConfig has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.FindOrders has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.Order has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.OrderId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.PlaceOrder has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.PlaceableOrder has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.item.OrderItem has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.sales.order.item.ProductId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Address has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Delivery has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryInfo has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DeliveryInfos has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.DispatchDelivery has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.FindDeliveries has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.OrderId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Person has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.Place has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.PrepareDelivery has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.delivery.listeners.DeliveryDispatchedListener has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.Dispatching has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.DispatchingSaga has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.OrderId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.shipping.dispatching.listeners.DispatchingListeners has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.Amount has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.FetchGoods has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.InStock has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.OrderId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.ProductId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.RemoveFetchedGoods has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.ToFetch has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.Warehouse has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.listeners.DeliveryDispatchedListener has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 com.ttulka.ecommerce.warehouse.listeners.OrderPlacedListener has no role. |
| WARNING | PARTITION_MISSING | DDDLENS-119 com.ttulka.ecommerce.sales.order.OrderPlaced belongs to no part. |
| WARNING | PARTITION_EMPTY | DDDLENS-124 Part portal contains no type. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.billing.payment.rest.PaymentController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.portal.web.CartController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.portal.web.CatalogController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.portal.web.OrderController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.shipping.delivery.rest.DeliveryController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |
| INFO | ADAPTER_OUTSIDE_PACKAGE | DDDLENS-153 com.ttulka.ecommerce.warehouse.rest.WarehouseController offers an interface but lies outside the package of inbound adapters; set adapters.in.package to classify it explicitly. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/ttulka/ddd-example-ecommerce @ `b48268eacfb2940d4d1237cfae09acea3bcc779e`
- 120 source file(s) compiled, 0 skipped, 0 type(s) not available
- Lombok 1.18.30: generated members through its agent

### Methods that could not be compiled (no calls)

- `com.ttulka.ecommerce.shipping.delivery.jdbc.FindDeliveriesJdbc#toDelivery`

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 12 | `CartController`, `CatalogController`, `DeliveryController`, `DeliveryDispatched`, `DeliveryPrepared` |
| `nestedTypes` | 9 | `Delivery.DeliveryAlreadyDispatchedException`, `Delivery.DeliveryAlreadyPreparedException`, `Order.OrderHasNoItemsException`, `Payment.PaymentAlreadyCollectedException`, `Payment.PaymentAlreadyRequestedException` |
