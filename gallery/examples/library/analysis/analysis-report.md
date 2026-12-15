# Analysis of library

## Summary

| | |
|---|---|
| Application | library 0.0.1-SNAPSHOT |
| dddlens | 0.4.0 |
| Status | partial |
| Profile | hexagonal (determined) |
| Base package | `io.pillopl.library` |
| Types in scope | 72 |
| with a role from the proposal | 43 |
| with a role from the code | 0 |
| without a role (open) | 29 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal | 0.58 | 0.58 | framework-free domain (mandatory, fulfilled): 49 types in catalogue.., lending.book.model.., lending.dailysheet.model.., lending.librarybranch.model.., lending.patron.model.., lending.patronprofile.model.. without framework references<br>aggregate (mandatory, fulfilled): 7 domain types with an identity held by no other<br>ports (mandatory, fulfilled): 2 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.60 | ports in both directions (mandatory, not fulfilled): 0 inbound and 2 outbound ports<br>adapters (mandatory, fulfilled): 15 types in the adapter packages<br>no aggregate (mandatory, not fulfilled): 7 domain types with an identity held by no other |
| layered | 0.00 | 0.32 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, not fulfilled): a framework-free domain package exists<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

| Id | Pattern | Role | Priority | Matches | Confidence | Evidence |
|---|---|---|---|---|---|---|
| `domain-services` | `lending.dailysheet.model.. class *Sheet` | DOMAIN_SERVICE | 0 | 2: CheckoutsToOverdueSheet, HoldsToExpireSheet | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.dailysheet.model.. |
| `domain-services-2` | `lending.patronprofile.model.. class *View` | DOMAIN_SERVICE | 0 | 2: CheckoutsView, HoldsView | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patronprofile.model.. |
| `events` | `lending.. extends DomainEvent` | DOMAIN_EVENT | 0 | 14: BookDuplicateHoldFound, PatronEvent, PatronEvent.BookCheckedOut, PatronEvent.BookCheckingOutFailed, PatronEvent.BookHoldCanceled, PatronEvent.BookHoldCancelingFailed, PatronEvent.BookHoldExpired, PatronEvent.BookHoldFailed, PatronEvent.BookPlacedOnHold, PatronEvent.BookPlacedOnHoldEvents, PatronEvent.BookReturned, PatronEvent.MaximumNumberOhHoldsReached, PatronEvent.OverdueCheckoutRegistered, PatronEvent.PatronCreated | high | SUPERTYPE own marker (DomainEvent) |
| `identities` | `lending.. class *Id` | IDENTITY | 0 | 2: LibraryBranchId, PatronId | high | NAME_SUFFIX Id; TYPE_KIND class |
| `commands` | `lending.patron.application.. class *Command` | DOMAIN_COMMAND | 0 | 3: CheckOutBookCommand, CancelHoldCommand, PlaceOnHoldCommand | high | SIGNATURE parameter of a use case; NAME_SUFFIX Command |
| `outbound-ports` | `lending.patron.application.hold.. interface` | SECONDARY_PORT | 0 | 2: FindAvailableBook, FindBookOnHold | high | SUPERTYPE implemented by an adapter; TYPE_KIND interface; PACKAGE lending.patron.application.hold.. |

## Single assignments

| Class | Role | Details | Confidence | Evidence |
|---|---|---|---|---|
| `io.pillopl.library.catalogue.BookInstanceAddedToCatalogue` | DOMAIN_EVENT |  | high | SUPERTYPE own marker (DomainEvent); TYPE_KIND class; PACKAGE catalogue.. |
| `io.pillopl.library.lending.book.model.AvailableBook` | AGGREGATE_ROOT | `identity: libraryBranch` | high | DEPENDENCY identity field (libraryBranch); PACKAGE lending.book.model.. |
| `io.pillopl.library.lending.book.model.BookOnHold` | AGGREGATE_ROOT | `identity: holdPlacedAt` | high | DEPENDENCY identity field (holdPlacedAt); PACKAGE lending.book.model.. |
| `io.pillopl.library.lending.book.model.CheckedOutBook` | AGGREGATE_ROOT | `identity: checkedOutAt` | high | DEPENDENCY identity field (checkedOutAt); PACKAGE lending.book.model.. |
| `io.pillopl.library.lending.dailysheet.model.ExpiredHold` | AGGREGATE_ROOT | `identity: patron` | high | DEPENDENCY identity field (patron); PACKAGE lending.dailysheet.model.. |
| `io.pillopl.library.lending.dailysheet.model.OverdueCheckout` | AGGREGATE_ROOT | `identity: patron` | high | DEPENDENCY identity field (patron); PACKAGE lending.dailysheet.model.. |
| `io.pillopl.library.lending.patron.application.checkout.CheckingOutBookOnHold` | APPLICATION_SERVICE |  | high | DEPENDENCY uses outbound ports; TYPE_KIND class; PACKAGE lending.patron.application.checkout.. |
| `io.pillopl.library.lending.patron.application.hold.CancelingHold` | APPLICATION_SERVICE |  | high | DEPENDENCY uses outbound ports; TYPE_KIND class; PACKAGE lending.patron.application.hold.. |
| `io.pillopl.library.lending.patron.application.hold.PlacingOnHold` | APPLICATION_SERVICE |  | high | DEPENDENCY uses outbound ports; TYPE_KIND class; PACKAGE lending.patron.application.hold.. |
| `io.pillopl.library.lending.patron.model.Allowance` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.Hold` | AGGREGATE_ROOT | `identity: libraryBranchId` | high | DEPENDENCY identity field (libraryBranchId); PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.Patron` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.PatronFactory` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.PatronHolds` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.PatronInformation` | AGGREGATE_ROOT | `identity: patronId` | high | DEPENDENCY identity field (patronId); PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patron.model.Rejection` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patron.model.. |
| `io.pillopl.library.lending.patronprofile.model.PatronProfile` | DOMAIN_SERVICE |  | high | SIGNATURE no state; TYPE_KIND class; PACKAGE lending.patronprofile.model.. |

## Scope and adapters

- Scope: `catalogue..`, `lending.book.application..`, `lending.book.model..`, `lending.dailysheet.model..`, `lending.librarybranch.model..`, `lending.patron.application..`, `lending.patron.model..`, `lending.patronprofile.model..`
- Roles inherited by implementations: no
- Adapter section: `in.package: lending.patronprofile.web..`, `out.package: lending.book.infrastructure..`, `out.portPackage: lending.patron.application.hold..`
- Ignored packages: none

## Partitioning

No bounded contexts proposed: fewer than two packages below the base package with layer packages of their own

## Open

Types without a role:
- `io.pillopl.library.catalogue.Author`
- `io.pillopl.library.catalogue.Book`
- `io.pillopl.library.catalogue.BookDatabaseRow`
- `io.pillopl.library.catalogue.BookId`
- `io.pillopl.library.catalogue.BookInstance`
- `io.pillopl.library.catalogue.Catalogue`
- `io.pillopl.library.catalogue.CatalogueConfiguration`
- `io.pillopl.library.catalogue.CatalogueDatabase`
- `io.pillopl.library.catalogue.CatalogueDatabaseConfig`
- `io.pillopl.library.catalogue.ISBN`
- `io.pillopl.library.catalogue.Title`
- `io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler`
- `io.pillopl.library.lending.book.application.PatronEventsHandler`
- `io.pillopl.library.lending.book.model.Book`
- `io.pillopl.library.lending.book.model.BookInformation`
- `io.pillopl.library.lending.book.model.BookRepository`
- `io.pillopl.library.lending.dailysheet.model.DailySheet`
- `io.pillopl.library.lending.patron.application.checkout.RegisteringOverdueCheckout`
- `io.pillopl.library.lending.patron.application.hold.ExpiringHolds`
- `io.pillopl.library.lending.patron.application.hold.HandleDuplicateHold`
- `io.pillopl.library.lending.patron.model.CheckoutDuration`
- `io.pillopl.library.lending.patron.model.HoldDuration`
- `io.pillopl.library.lending.patron.model.NumberOfDays`
- `io.pillopl.library.lending.patron.model.OverdueCheckouts`
- `io.pillopl.library.lending.patron.model.Patrons`
- `io.pillopl.library.lending.patron.model.PlacingOnHoldPolicy`
- `io.pillopl.library.lending.patronprofile.model.Checkout`
- `io.pillopl.library.lending.patronprofile.model.Hold`
- `io.pillopl.library.lending.patronprofile.model.PatronProfiles`

Findings of the self-check:
- WARNING DDDLENS-103 io.pillopl.library.catalogue.Author has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.Book has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.BookDatabaseRow has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.BookId has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.BookInstance has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.Catalogue has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.CatalogueConfiguration has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.CatalogueDatabase has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.CatalogueDatabaseConfig has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.ISBN has no role.
- WARNING DDDLENS-103 io.pillopl.library.catalogue.Title has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.book.application.CreateAvailableBookOnInstanceAddedEventHandler has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.book.application.PatronEventsHandler has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.book.model.Book has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.book.model.BookInformation has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.book.model.BookRepository has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.dailysheet.model.DailySheet has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.application.checkout.RegisteringOverdueCheckout has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.application.hold.ExpiringHolds has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.application.hold.HandleDuplicateHold has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.CheckoutDuration has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.HoldDuration has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.NumberOfDays has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.OverdueCheckouts has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.Patrons has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patron.model.PlacingOnHoldPolicy has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patronprofile.model.Checkout has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patronprofile.model.Hold has no role.
- WARNING DDDLENS-103 io.pillopl.library.lending.patronprofile.model.PatronProfiles has no role.

## Deviations

Agreement with the existing configuration: 100.0 % (72 of 72 types).

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 21 | `Allowance`, `BookInstanceAddedToCatalogue`, `CancelHoldCommand`, `CancelingHold`, `CheckOutBookCommand` |
| `nestedTypes` | 1 | `Rejection.Reason` |

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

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
