# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 7 |
| IDENTITY | 2 |
| DOMAIN_EVENT | 15 |
| DOMAIN_SERVICE | 10 |
| APPLICATION_SERVICE | 3 |
| DOMAIN_COMMAND | 3 |
| SECONDARY_PORT | 2 |
| ERROR | 0 |
| WARNING | 29 |
| INFO | 1 |
| Source files | 85 |
| Lines of code (without blank lines) | 2731 |
| Largest classes (lines) | `io.pillopl.library.lending.patron.model.PatronEvent` (209), `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel` (162), `io.pillopl.library.lending.patronprofile.web.PatronProfileController` (158), `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository` (126), `io.pillopl.library.lending.book.application.PatronEventsHandler` (96) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `io.pillopl.library.catalogue.BookInstanceAddedToCatalogue` | DOMAIN_EVENT |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.book.model.AvailableBook` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.book.model.AvailableBook] |  |
| `io.pillopl.library.lending.book.model.BookDuplicateHoldFound` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.book.model.BookOnHold` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.book.model.BookOnHold] |  |
| `io.pillopl.library.lending.book.model.CheckedOutBook` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.book.model.CheckedOutBook] |  |
| `io.pillopl.library.lending.dailysheet.model.CheckoutsToOverdueSheet` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.dailysheet.model.ExpiredHold` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.dailysheet.model.ExpiredHold] |  |
| `io.pillopl.library.lending.dailysheet.model.HoldsToExpireSheet` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.dailysheet.model.OverdueCheckout` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.dailysheet.model.OverdueCheckout] |  |
| `io.pillopl.library.lending.librarybranch.model.LibraryBranchId` | IDENTITY |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.checkout.CheckOutBookCommand` | DOMAIN_COMMAND |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold` | APPLICATION_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.CancelHoldCommand` | DOMAIN_COMMAND |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.CancelingHold` | APPLICATION_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.FindAvailableBook` |  | SECONDARY_PORT | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.FindBookOnHold` |  | SECONDARY_PORT | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.PlaceOnHoldCommand` | DOMAIN_COMMAND |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.application.hold.PlacingOnHold` | APPLICATION_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.Allowance` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.Hold` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.patron.model.Hold] |  |
| `io.pillopl.library.lending.patron.model.Patron` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.PatronEvent` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookCheckedOut` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookCheckingOutFailed` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookHoldCanceled` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookHoldCancelingFailed` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookHoldExpired` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookHoldFailed` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookPlacedOnHold` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookPlacedOnHoldEvents` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$BookReturned` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$MaximumNumberOhHoldsReached` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$OverdueCheckoutRegistered` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronEvent$PatronCreated` | DOMAIN_EVENT |  | YAML_RULE events (priority 0) |  |
| `io.pillopl.library.lending.patron.model.PatronFactory` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.PatronHolds` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.PatronId` | IDENTITY |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patron.model.PatronInformation` | AGGREGATE_ROOT |  | YAML_CLASS classes[lending.patron.model.PatronInformation] |  |
| `io.pillopl.library.lending.patron.model.Rejection` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patronprofile.model.CheckoutsView` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patronprofile.model.HoldsView` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |
| `io.pillopl.library.lending.patronprofile.model.PatronProfile` | DOMAIN_SERVICE |  | CONVENTION profileRules:hexagonal |  |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| CheckingOutBookOnHold | WRITE | CheckOutBookCommand |  |  |  |  | CheckingOutBookOnHold (no inbound adapter) |
| CancelingHold | WRITE | CancelHoldCommand | PatronProfileController |  |  |  |  |
| PlacingOnHold | WRITE | PlaceOnHoldCommand | PatronProfileController |  |  |  |  |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.Author has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.Book has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.BookDatabaseRow has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.BookId has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.BookInstance has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.Catalogue has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.CatalogueConfiguration has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.CatalogueDatabase has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.CatalogueDatabaseConfig has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.ISBN has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.catalogue.Title has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.book.application.PatronEventsHandler has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.book.model.Book has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.book.model.BookInformation has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.book.model.BookRepository has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.dailysheet.model.DailySheet has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.application.checkout.RegisteringOverdueCheckout has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.application.hold.ExpiringHolds has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.application.hold.HandleDuplicateHold has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.CheckoutDuration has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.HoldDuration has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.NumberOfDays has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.OverdueCheckouts has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.Patrons has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patron.model.PlacingOnHoldPolicy has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patronprofile.model.Checkout has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patronprofile.model.Hold has no role. |
| WARNING | UNASSIGNED_IN_SCOPE | DDDLENS-103 io.pillopl.library.lending.patronprofile.model.PatronProfiles has no role. |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case CheckingOutBookOnHold: the chain ends at CheckingOutBookOnHold (no inbound adapter). |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/ddd-by-examples/library @ `5225ff7a0f0c1e0751b91cdd64f925cd001d7555`
- 85 source file(s) compiled, 0 skipped, 1 type(s) not available
- Lombok 1.18.4: generated members through its agent

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `__` | `io.pillopl.library.lending.patronprofile.web.PatronProfileController` |

### Methods that could not be compiled (no calls)

- `io.pillopl.library.catalogue.Book#<init>`
- `io.pillopl.library.catalogue.BookInstance#instanceOf`
- `io.pillopl.library.catalogue.BookInstanceAddedToCatalogue#<init>`
- `io.pillopl.library.catalogue.BookInstanceAddedToCatalogue#getEventId`
- `io.pillopl.library.catalogue.BookInstanceAddedToCatalogue#getWhen`
- `io.pillopl.library.catalogue.Catalogue#<init>`
- `io.pillopl.library.catalogue.CatalogueConfiguration#catalogue`
- `io.pillopl.library.catalogue.CatalogueConfiguration#catalogueDatabase`
- `io.pillopl.library.catalogue.CatalogueDatabase#<init>`
- `io.pillopl.library.catalogue.CatalogueDatabase#findBy`
- `io.pillopl.library.catalogue.CatalogueDatabase#saveNew`
- `io.pillopl.library.commons.aggregates.Version#zero`
- `io.pillopl.library.commons.events.publisher.DomainEventsConfig#domainEvents`
- `io.pillopl.library.commons.events.publisher.JustForwardDomainEventPublisher#<init>`
- `io.pillopl.library.commons.events.publisher.MeteredDomainEventPublisher#<init>`
- `io.pillopl.library.commons.events.publisher.StoreAndForwardDomainEventPublisher#<init>`
- `io.pillopl.library.lending.LendingDatabaseConfig#<init>`
- `io.pillopl.library.lending.LendingDatabaseConfig#dataSource`
- `io.pillopl.library.lending.LendingDatabaseConfig#init`
- `io.pillopl.library.lending.LendingDatabaseConfig#jdbcTemplate`
- `io.pillopl.library.lending.LendingDatabaseConfig#operations`
- `io.pillopl.library.lending.LendingDatabaseConfig#transactionManager`
- `io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler#<init>`
- `io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler#handle`
- `io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler#ourLibraryBranch`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#<init>`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handle`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handleBookCheckedOut`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handleBookHoldCanceled`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handleBookHoldExpired`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handleBookPlacedOnHold`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#handleBookReturned`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#raiseDuplicateHoldFoundEvent`
- `io.pillopl.library.lending.book.application.PatronEventsHandler#saveBook`
- `io.pillopl.library.lending.book.infrastructure.BookConfiguration#bookDatabaseRepository`
- `io.pillopl.library.lending.book.infrastructure.BookConfiguration#bookEventsHandler`
- `io.pillopl.library.lending.book.infrastructure.BookConfiguration#createAvailableBookOnInstanceAddedEventHandler`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseEntity#toAvailableBook`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseEntity#toBookOnHold`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseEntity#toCheckedOutBook`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#<init>`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#findAvailableBookBy`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#findBookById`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#findBookOnHold`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#findBy`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#insert`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#insertNew`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#save`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#update`
- `io.pillopl.library.lending.book.infrastructure.BookDatabaseRepository#updateOptimistically`
- `io.pillopl.library.lending.book.model.AvailableBook#<init>`
- `io.pillopl.library.lending.book.model.AvailableBook#getBookId`
- `io.pillopl.library.lending.book.model.AvailableBook#getBookInformation`
- `io.pillopl.library.lending.book.model.AvailableBook#getVersion`
- `io.pillopl.library.lending.book.model.AvailableBook#handle`
- `io.pillopl.library.lending.book.model.AvailableBook#isRestricted`
- `io.pillopl.library.lending.book.model.Book#bookId`
- `io.pillopl.library.lending.book.model.Book#type`
- `io.pillopl.library.lending.book.model.BookDuplicateHoldFound#getEventId`
- `io.pillopl.library.lending.book.model.BookDuplicateHoldFound#getWhen`
- `io.pillopl.library.lending.book.model.BookOnHold#<init>`
- `io.pillopl.library.lending.book.model.BookOnHold#getBookId`
- `io.pillopl.library.lending.book.model.BookOnHold#getBookInformation`
- `io.pillopl.library.lending.book.model.BookOnHold#getVersion`
- `io.pillopl.library.lending.book.model.BookOnHold#handle`
- `io.pillopl.library.lending.book.model.CheckedOutBook#<init>`
- `io.pillopl.library.lending.book.model.CheckedOutBook#getBookId`
- `io.pillopl.library.lending.book.model.CheckedOutBook#getBookInformation`
- `io.pillopl.library.lending.book.model.CheckedOutBook#getVersion`
- `io.pillopl.library.lending.book.model.CheckedOutBook#handle`
- `io.pillopl.library.lending.dailysheet.infrastructure.DailySheetConfiguration#sheetsReadModel`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#<init>`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#createNewCheckout`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#createNewHold`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#handle`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#insertAsReturnedWithCheckedOutEventMissing`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#markAsReturned`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#queryForCheckoutsToOverdue`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#queryForHoldsToExpireSheet`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#toExpiredHold`
- `io.pillopl.library.lending.dailysheet.infrastructure.SheetsReadModel#toOverdueCheckout`
- `io.pillopl.library.lending.dailysheet.model.ExpiredHold#<init>`
- `io.pillopl.library.lending.dailysheet.model.OverdueCheckout#<init>`
- `io.pillopl.library.lending.patron.application.checkout.CheckOutBookCommand#create`
- `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold#<init>`
- `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold#checkOut`
- `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold#find`
- `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold#publishEvents`
- `io.pillopl.library.lending.patron.application.checkout.RegisteringOverdueCheckout#<init>`
- `io.pillopl.library.lending.patron.application.hold.CancelingHold#<init>`
- `io.pillopl.library.lending.patron.application.hold.CancelingHold#cancelHold`
- `io.pillopl.library.lending.patron.application.hold.CancelingHold#find`
- `io.pillopl.library.lending.patron.application.hold.CancelingHold#publishEvents`
- `io.pillopl.library.lending.patron.application.hold.ExpiringHolds#<init>`
- `io.pillopl.library.lending.patron.application.hold.HandleDuplicateHold#cancelHoldCommandFrom`
- `io.pillopl.library.lending.patron.application.hold.PlaceOnHoldCommand#closeEnded`
- `io.pillopl.library.lending.patron.application.hold.PlaceOnHoldCommand#openEnded`
- `io.pillopl.library.lending.patron.application.hold.PlacingOnHold#<init>`
- `io.pillopl.library.lending.patron.application.hold.PlacingOnHold#find`
- `io.pillopl.library.lending.patron.application.hold.PlacingOnHold#placeOnHold`
- `io.pillopl.library.lending.patron.application.hold.PlacingOnHold#publishEvents`
- `io.pillopl.library.lending.patron.infrastructure.DomainModelMapper#<init>`
- `io.pillopl.library.lending.patron.infrastructure.DomainModelMapper#map`
- `io.pillopl.library.lending.patron.infrastructure.DomainModelMapper#mapPatronHolds`
- `io.pillopl.library.lending.patron.infrastructure.DomainModelMapper#mapPatronOverdueCheckouts`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#cancelingHold`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#checkingOutBookOnHold`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#expiringHolds`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#patronRepository`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#placingOnHold`
- `io.pillopl.library.lending.patron.infrastructure.PatronConfiguration#registeringOverdueCheckout`
- `io.pillopl.library.lending.patron.infrastructure.PatronDatabaseEntity#<init>`
- `io.pillopl.library.lending.patron.infrastructure.PatronDatabaseEntity#handle`
- `io.pillopl.library.lending.patron.infrastructure.PatronsDatabaseRepository#<init>`
- `io.pillopl.library.lending.patron.infrastructure.PatronsDatabaseRepository#createNewPatron`
- `io.pillopl.library.lending.patron.infrastructure.PatronsDatabaseRepository#findBy`
- `io.pillopl.library.lending.patron.infrastructure.PatronsDatabaseRepository#handleNextEvent`
- `io.pillopl.library.lending.patron.model.CheckoutDuration#to`
- `io.pillopl.library.lending.patron.model.HoldDuration#closeEnded`
- `io.pillopl.library.lending.patron.model.Patron#<init>`
- `io.pillopl.library.lending.patron.model.Patron#cancelHold`
- `io.pillopl.library.lending.patron.model.Patron#checkOut`
- `io.pillopl.library.lending.patron.model.Patron#placeOnHold`
- `io.pillopl.library.lending.patron.model.PatronEvent#patronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckedOut#bookCheckedOutNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckedOut#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckedOut#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckedOut#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckingOutFailed#bookCheckingOutFailedNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckingOutFailed#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckingOutFailed#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookCheckingOutFailed#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCanceled#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCanceled#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCanceled#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCanceled#holdCanceledNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCancelingFailed#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCancelingFailed#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCancelingFailed#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldCancelingFailed#holdCancelingFailedNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldExpired#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldExpired#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldExpired#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldExpired#now`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldFailed#bookHoldFailedNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldFailed#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldFailed#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookHoldFailed#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHold#bookPlacedOnHoldNow`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHold#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHold#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHold#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHoldEvents#events`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHoldEvents#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookPlacedOnHoldEvents#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookReturned#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookReturned#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.BookReturned#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.MaximumNumberOhHoldsReached#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.MaximumNumberOhHoldsReached#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.MaximumNumberOhHoldsReached#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.MaximumNumberOhHoldsReached#now`
- `io.pillopl.library.lending.patron.model.PatronEvent.OverdueCheckoutRegistered#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.OverdueCheckoutRegistered#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.OverdueCheckoutRegistered#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.OverdueCheckoutRegistered#now`
- `io.pillopl.library.lending.patron.model.PatronEvent.PatronCreated#getEventId`
- `io.pillopl.library.lending.patron.model.PatronEvent.PatronCreated#getPatronId`
- `io.pillopl.library.lending.patron.model.PatronEvent.PatronCreated#getWhen`
- `io.pillopl.library.lending.patron.model.PatronEvent.PatronCreated#now`
- `io.pillopl.library.lending.patron.model.PatronFactory#<init>`
- `io.pillopl.library.lending.patron.model.PatronFactory#create`
- `io.pillopl.library.lending.patron.model.PatronHolds#a`
- `io.pillopl.library.lending.patron.model.PlacingOnHoldPolicy#<clinit>`
- `io.pillopl.library.lending.patron.model.PlacingOnHoldPolicy#allCurrentPolicies`
- `io.pillopl.library.lending.patron.model.Rejection#withReason`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileConfiguration#patronProfilesReadModel`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#<init>`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#fetchFor`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#findCurrentCheckoutsFor`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#findCurrentHoldsFor`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#toCheckout`
- `io.pillopl.library.lending.patronprofile.infrastructure.PatronProfileReadModel#toHold`
- `io.pillopl.library.lending.patronprofile.model.Checkout#<init>`
- `io.pillopl.library.lending.patronprofile.model.Hold#<init>`
- `io.pillopl.library.lending.patronprofile.model.PatronProfile#findCheckout`
- `io.pillopl.library.lending.patronprofile.model.PatronProfile#findHold`
- `io.pillopl.library.lending.patronprofile.web.Checkout#<init>`
- `io.pillopl.library.lending.patronprofile.web.Hold#<init>`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#<init>`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#cancelHold`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#findCheckout`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#findCheckouts`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#findHold`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#findHolds`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#placeHold`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#resourceWithLinkToCheckoutSelf`
- `io.pillopl.library.lending.patronprofile.web.PatronProfileController#resourceWithLinkToHoldSelf`
- `io.pillopl.library.lending.patronprofile.web.PlaceHoldRequest#<init>`

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 21 | `Allowance`, `BookInstanceAddedToCatalogue`, `CancelHoldCommand`, `CancelingHold`, `CheckOutBookCommand` |
| `nestedTypes` | 1 | `Rejection.Reason` |
