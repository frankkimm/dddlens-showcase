# miragon-training – diagrams

miragon-training 1.0-SNAPSHOT · dddlens 0.3.0-SNAPSHOT

- [Sequence diagrams](#sequence-diagrams)
  - [Sequence StartBikeSubscription](#sequence-startbikesubscription)
  - [Sequence SubscribeToNewsletter](#sequence-subscribetonewsletter)
  - [Sequence CheckBikeAvailability](#sequence-checkbikeavailability)
  - [Sequence NotifyBikeCancelation](#sequence-notifybikecancelation)
  - [Sequence SendBikeWelcomeMail](#sequence-sendbikewelcomemail)
  - [Sequence ShipBike](#sequence-shipbike)
  - [Sequence AbortSubscription](#sequence-abortsubscription)
  - [Sequence ConfirmSubscription](#sequence-confirmsubscription)
- [Domain model](#domain-model)
  - [Overview](#overview)
  - [Aggregate NewsletterSubscription](#aggregate-newslettersubscription)
  - [Aggregate BikeSubscription](#aggregate-bikesubscription)
- [Inbound adapters](#inbound-adapters)
  - [Inbound adapter overview](#inbound-adapter-overview)
  - [Inbound adapter BikeSubscriptionMessageController](#inbound-adapter-bikesubscriptionmessagecontroller)
  - [Inbound adapter StartBikeSubscriptionController](#inbound-adapter-startbikesubscriptioncontroller)
  - [Inbound adapter SearchProcessInstancesController](#inbound-adapter-searchprocessinstancescontroller)
  - [Inbound adapter ConfirmSubscriptionController](#inbound-adapter-confirmsubscriptioncontroller)
  - [Inbound adapter SubscribeToNewsletterController](#inbound-adapter-subscribetonewslettercontroller)
  - [Inbound adapter CheckBikeAvailabilityWorker](#inbound-adapter-checkbikeavailabilityworker)
  - [Inbound adapter NotifyBikeCancelationWorker](#inbound-adapter-notifybikecancelationworker)
  - [Inbound adapter SendBikeConfirmationMailWorker](#inbound-adapter-sendbikeconfirmationmailworker)
  - [Inbound adapter SendBikeWelcomeMailWorker](#inbound-adapter-sendbikewelcomemailworker)
  - [Inbound adapter SendPaymentReminderWorker](#inbound-adapter-sendpaymentreminderworker)
  - [Inbound adapter SendRejectionMailWorker](#inbound-adapter-sendrejectionmailworker)
  - [Inbound adapter ShipBikeWorker](#inbound-adapter-shipbikeworker)
  - [Inbound adapter AbortRegistrationWorker](#inbound-adapter-abortregistrationworker)
  - [Inbound adapter SendConfirmationMailWorker](#inbound-adapter-sendconfirmationmailworker)
  - [Inbound adapter SendWelcomeMailWorker](#inbound-adapter-sendwelcomemailworker)
- [Outbound adapters](#outbound-adapters)
  - [Outbound adapter overview](#outbound-adapter-overview)
  - [Outbound adapter NewsletterSubscription](#outbound-adapter-newslettersubscription)
  - [Outbound adapter BikeSubscription](#outbound-adapter-bikesubscription)
  - [Outbound adapter other](#outbound-adapter-other)
- [Use cases](#use-cases)
  - [Use case CheckBikeAvailabilityUseCase](#use-case-checkbikeavailabilityusecase)
  - [Use case NotifyBikeCancelationUseCase](#use-case-notifybikecancelationusecase)
  - [Use case SendBikeConfirmationMailUseCase](#use-case-sendbikeconfirmationmailusecase)
  - [Use case SendBikeWelcomeMailUseCase](#use-case-sendbikewelcomemailusecase)
  - [Use case SendPaymentReminderUseCase](#use-case-sendpaymentreminderusecase)
  - [Use case SendRejectionMailUseCase](#use-case-sendrejectionmailusecase)
  - [Use case ShipBikeUseCase](#use-case-shipbikeusecase)
  - [Use case StartBikeSubscriptionUseCase](#use-case-startbikesubscriptionusecase)
  - [Use case AbortSubscriptionUseCase](#use-case-abortsubscriptionusecase)
  - [Use case ConfirmSubscriptionUseCase](#use-case-confirmsubscriptionusecase)
  - [Use case SendConfirmationMailUseCase](#use-case-sendconfirmationmailusecase)
  - [Use case SendWelcomeMailUseCase](#use-case-sendwelcomemailusecase)
  - [Use case SubscribeToNewsletterUseCase](#use-case-subscribetonewsletterusecase)

## Sequence diagrams

### Sequence StartBikeSubscription

[![Sequence StartBikeSubscription](sequences/sequence-StartBikeSubscription.plantuml.svg)](sequences/sequence-StartBikeSubscription.plantuml.svg)

[PlantUML](sequences/sequence-StartBikeSubscription.puml)

### Sequence SubscribeToNewsletter

[![Sequence SubscribeToNewsletter](sequences/sequence-SubscribeToNewsletter.plantuml.svg)](sequences/sequence-SubscribeToNewsletter.plantuml.svg)

[PlantUML](sequences/sequence-SubscribeToNewsletter.puml)

### Sequence CheckBikeAvailability

[![Sequence CheckBikeAvailability](sequences/sequence-CheckBikeAvailability.plantuml.svg)](sequences/sequence-CheckBikeAvailability.plantuml.svg)

[PlantUML](sequences/sequence-CheckBikeAvailability.puml)

### Sequence NotifyBikeCancelation

[![Sequence NotifyBikeCancelation](sequences/sequence-NotifyBikeCancelation.plantuml.svg)](sequences/sequence-NotifyBikeCancelation.plantuml.svg)

[PlantUML](sequences/sequence-NotifyBikeCancelation.puml)

### Sequence SendBikeWelcomeMail

[![Sequence SendBikeWelcomeMail](sequences/sequence-SendBikeWelcomeMail.plantuml.svg)](sequences/sequence-SendBikeWelcomeMail.plantuml.svg)

[PlantUML](sequences/sequence-SendBikeWelcomeMail.puml)

### Sequence ShipBike

[![Sequence ShipBike](sequences/sequence-ShipBike.plantuml.svg)](sequences/sequence-ShipBike.plantuml.svg)

[PlantUML](sequences/sequence-ShipBike.puml)

### Sequence AbortSubscription

[![Sequence AbortSubscription](sequences/sequence-AbortSubscription.plantuml.svg)](sequences/sequence-AbortSubscription.plantuml.svg)

[PlantUML](sequences/sequence-AbortSubscription.puml)

### Sequence ConfirmSubscription

[![Sequence ConfirmSubscription](sequences/sequence-ConfirmSubscription.plantuml.svg)](sequences/sequence-ConfirmSubscription.plantuml.svg)

[PlantUML](sequences/sequence-ConfirmSubscription.puml)

## Domain model

### Overview

[![Overview](domain/overview.plantuml.svg)](domain/overview.plantuml.svg)

[PlantUML](domain/overview.puml)

### Aggregate NewsletterSubscription

[![Aggregate NewsletterSubscription](domain/aggregate-NewsletterSubscription.plantuml.svg)](domain/aggregate-NewsletterSubscription.plantuml.svg)

[PlantUML](domain/aggregate-NewsletterSubscription.puml)

### Aggregate BikeSubscription

[![Aggregate BikeSubscription](domain/aggregate-BikeSubscription.plantuml.svg)](domain/aggregate-BikeSubscription.plantuml.svg)

[PlantUML](domain/aggregate-BikeSubscription.puml)

## Inbound adapters

### Inbound adapter overview

[![Inbound adapter overview](adapter-in/adapter-in-overview.plantuml.svg)](adapter-in/adapter-in-overview.plantuml.svg)

[PlantUML](adapter-in/adapter-in-overview.puml)

### Inbound adapter BikeSubscriptionMessageController

[![Inbound adapter BikeSubscriptionMessageController](adapter-in/adapter-in-BikeSubscriptionMessageController.plantuml.svg)](adapter-in/adapter-in-BikeSubscriptionMessageController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-BikeSubscriptionMessageController.puml)

### Inbound adapter StartBikeSubscriptionController

[![Inbound adapter StartBikeSubscriptionController](adapter-in/adapter-in-StartBikeSubscriptionController.plantuml.svg)](adapter-in/adapter-in-StartBikeSubscriptionController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-StartBikeSubscriptionController.puml)

### Inbound adapter SearchProcessInstancesController

[![Inbound adapter SearchProcessInstancesController](adapter-in/adapter-in-SearchProcessInstancesController.plantuml.svg)](adapter-in/adapter-in-SearchProcessInstancesController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SearchProcessInstancesController.puml)

### Inbound adapter ConfirmSubscriptionController

[![Inbound adapter ConfirmSubscriptionController](adapter-in/adapter-in-ConfirmSubscriptionController.plantuml.svg)](adapter-in/adapter-in-ConfirmSubscriptionController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-ConfirmSubscriptionController.puml)

### Inbound adapter SubscribeToNewsletterController

[![Inbound adapter SubscribeToNewsletterController](adapter-in/adapter-in-SubscribeToNewsletterController.plantuml.svg)](adapter-in/adapter-in-SubscribeToNewsletterController.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SubscribeToNewsletterController.puml)

### Inbound adapter CheckBikeAvailabilityWorker

[![Inbound adapter CheckBikeAvailabilityWorker](adapter-in/adapter-in-CheckBikeAvailabilityWorker.plantuml.svg)](adapter-in/adapter-in-CheckBikeAvailabilityWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-CheckBikeAvailabilityWorker.puml)

### Inbound adapter NotifyBikeCancelationWorker

[![Inbound adapter NotifyBikeCancelationWorker](adapter-in/adapter-in-NotifyBikeCancelationWorker.plantuml.svg)](adapter-in/adapter-in-NotifyBikeCancelationWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-NotifyBikeCancelationWorker.puml)

### Inbound adapter SendBikeConfirmationMailWorker

[![Inbound adapter SendBikeConfirmationMailWorker](adapter-in/adapter-in-SendBikeConfirmationMailWorker.plantuml.svg)](adapter-in/adapter-in-SendBikeConfirmationMailWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendBikeConfirmationMailWorker.puml)

### Inbound adapter SendBikeWelcomeMailWorker

[![Inbound adapter SendBikeWelcomeMailWorker](adapter-in/adapter-in-SendBikeWelcomeMailWorker.plantuml.svg)](adapter-in/adapter-in-SendBikeWelcomeMailWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendBikeWelcomeMailWorker.puml)

### Inbound adapter SendPaymentReminderWorker

[![Inbound adapter SendPaymentReminderWorker](adapter-in/adapter-in-SendPaymentReminderWorker.plantuml.svg)](adapter-in/adapter-in-SendPaymentReminderWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendPaymentReminderWorker.puml)

### Inbound adapter SendRejectionMailWorker

[![Inbound adapter SendRejectionMailWorker](adapter-in/adapter-in-SendRejectionMailWorker.plantuml.svg)](adapter-in/adapter-in-SendRejectionMailWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendRejectionMailWorker.puml)

### Inbound adapter ShipBikeWorker

[![Inbound adapter ShipBikeWorker](adapter-in/adapter-in-ShipBikeWorker.plantuml.svg)](adapter-in/adapter-in-ShipBikeWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-ShipBikeWorker.puml)

### Inbound adapter AbortRegistrationWorker

[![Inbound adapter AbortRegistrationWorker](adapter-in/adapter-in-AbortRegistrationWorker.plantuml.svg)](adapter-in/adapter-in-AbortRegistrationWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-AbortRegistrationWorker.puml)

### Inbound adapter SendConfirmationMailWorker

[![Inbound adapter SendConfirmationMailWorker](adapter-in/adapter-in-SendConfirmationMailWorker.plantuml.svg)](adapter-in/adapter-in-SendConfirmationMailWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendConfirmationMailWorker.puml)

### Inbound adapter SendWelcomeMailWorker

[![Inbound adapter SendWelcomeMailWorker](adapter-in/adapter-in-SendWelcomeMailWorker.plantuml.svg)](adapter-in/adapter-in-SendWelcomeMailWorker.plantuml.svg)

[PlantUML](adapter-in/adapter-in-SendWelcomeMailWorker.puml)

## Outbound adapters

### Outbound adapter overview

[![Outbound adapter overview](adapter-out/adapter-out-overview.plantuml.svg)](adapter-out/adapter-out-overview.plantuml.svg)

[PlantUML](adapter-out/adapter-out-overview.puml)

### Outbound adapter NewsletterSubscription

[![Outbound adapter NewsletterSubscription](adapter-out/adapter-out-NewsletterSubscription.plantuml.svg)](adapter-out/adapter-out-NewsletterSubscription.plantuml.svg)

[PlantUML](adapter-out/adapter-out-NewsletterSubscription.puml)

### Outbound adapter BikeSubscription

[![Outbound adapter BikeSubscription](adapter-out/adapter-out-BikeSubscription.plantuml.svg)](adapter-out/adapter-out-BikeSubscription.plantuml.svg)

[PlantUML](adapter-out/adapter-out-BikeSubscription.puml)

### Outbound adapter other

[![Outbound adapter other](adapter-out/adapter-out-other.plantuml.svg)](adapter-out/adapter-out-other.plantuml.svg)

[PlantUML](adapter-out/adapter-out-other.puml)

## Use cases

### Use case CheckBikeAvailabilityUseCase

[![Use case CheckBikeAvailabilityUseCase](use-cases/use-case-CheckBikeAvailabilityUseCase.plantuml.svg)](use-cases/use-case-CheckBikeAvailabilityUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-CheckBikeAvailabilityUseCase.puml)

### Use case NotifyBikeCancelationUseCase

[![Use case NotifyBikeCancelationUseCase](use-cases/use-case-NotifyBikeCancelationUseCase.plantuml.svg)](use-cases/use-case-NotifyBikeCancelationUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-NotifyBikeCancelationUseCase.puml)

### Use case SendBikeConfirmationMailUseCase

[![Use case SendBikeConfirmationMailUseCase](use-cases/use-case-SendBikeConfirmationMailUseCase.plantuml.svg)](use-cases/use-case-SendBikeConfirmationMailUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendBikeConfirmationMailUseCase.puml)

### Use case SendBikeWelcomeMailUseCase

[![Use case SendBikeWelcomeMailUseCase](use-cases/use-case-SendBikeWelcomeMailUseCase.plantuml.svg)](use-cases/use-case-SendBikeWelcomeMailUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendBikeWelcomeMailUseCase.puml)

### Use case SendPaymentReminderUseCase

[![Use case SendPaymentReminderUseCase](use-cases/use-case-SendPaymentReminderUseCase.plantuml.svg)](use-cases/use-case-SendPaymentReminderUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendPaymentReminderUseCase.puml)

### Use case SendRejectionMailUseCase

[![Use case SendRejectionMailUseCase](use-cases/use-case-SendRejectionMailUseCase.plantuml.svg)](use-cases/use-case-SendRejectionMailUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendRejectionMailUseCase.puml)

### Use case ShipBikeUseCase

[![Use case ShipBikeUseCase](use-cases/use-case-ShipBikeUseCase.plantuml.svg)](use-cases/use-case-ShipBikeUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-ShipBikeUseCase.puml)

### Use case StartBikeSubscriptionUseCase

[![Use case StartBikeSubscriptionUseCase](use-cases/use-case-StartBikeSubscriptionUseCase.plantuml.svg)](use-cases/use-case-StartBikeSubscriptionUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-StartBikeSubscriptionUseCase.puml)

### Use case AbortSubscriptionUseCase

[![Use case AbortSubscriptionUseCase](use-cases/use-case-AbortSubscriptionUseCase.plantuml.svg)](use-cases/use-case-AbortSubscriptionUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-AbortSubscriptionUseCase.puml)

### Use case ConfirmSubscriptionUseCase

[![Use case ConfirmSubscriptionUseCase](use-cases/use-case-ConfirmSubscriptionUseCase.plantuml.svg)](use-cases/use-case-ConfirmSubscriptionUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-ConfirmSubscriptionUseCase.puml)

### Use case SendConfirmationMailUseCase

[![Use case SendConfirmationMailUseCase](use-cases/use-case-SendConfirmationMailUseCase.plantuml.svg)](use-cases/use-case-SendConfirmationMailUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendConfirmationMailUseCase.puml)

### Use case SendWelcomeMailUseCase

[![Use case SendWelcomeMailUseCase](use-cases/use-case-SendWelcomeMailUseCase.plantuml.svg)](use-cases/use-case-SendWelcomeMailUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SendWelcomeMailUseCase.puml)

### Use case SubscribeToNewsletterUseCase

[![Use case SubscribeToNewsletterUseCase](use-cases/use-case-SubscribeToNewsletterUseCase.plantuml.svg)](use-cases/use-case-SubscribeToNewsletterUseCase.plantuml.svg)

[PlantUML](use-cases/use-case-SubscribeToNewsletterUseCase.puml)
