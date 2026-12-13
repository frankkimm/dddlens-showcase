# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 2 |
| VALUE_OBJECT | 2 |
| IDENTITY | 4 |
| REPOSITORY | 4 |
| APPLICATION_SERVICE | 26 |
| DOMAIN_COMMAND | 2 |
| OUTBOUND_SERVICE | 4 |
| ERROR | 0 |
| WARNING | 4 |
| INFO | 1 |
| Source files | 74 |
| Lines of code (without blank lines) | 2496 |
| Largest classes (lines) | `io.miragon.example.adapter.process.generated.BikeSubscriptionSignupProcessApi` (553), `io.miragon.example.adapter.process.generated.NewsletterSubscriptionProcessApi` (379), `io.miragon.example.domain.bike.BikeSubscription` (81), `io.miragon.example.adapter.process.config.ProcessEngineApi` (67), `io.miragon.example.adapter.outbound.db.bike.BikeSubscriptionEntity` (62) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `io.miragon.example.adapter.outbound.db.bike.BikeSubscriptionPersistenceAdapter` | REPOSITORY |  | HEURISTIC inheritRoleToSubtypes via BikeSubscriptionRepository |  |
| `io.miragon.example.adapter.outbound.db.newsletter.NewsletterSubscriptionPersistenceAdapter` | REPOSITORY |  | HEURISTIC inheritRoleToSubtypes via NewsletterSubscriptionRepository |  |
| `io.miragon.example.adapter.outbound.zeebe.bike.BikeSubscriptionProcessAdapter` | OUTBOUND_SERVICE |  | HEURISTIC inheritRoleToSubtypes via BikeSubscriptionProcess |  |
| `io.miragon.example.adapter.outbound.zeebe.newsletter.NewsletterSubscriptionProcessAdapter` | OUTBOUND_SERVICE |  | HEURISTIC inheritRoleToSubtypes via NewsletterSubscriptionProcess |  |
| `io.miragon.example.application.port.inbound.bike.CheckBikeAvailabilityUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.NotifyBikeCancelationUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.SendBikeConfirmationMailUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.SendBikeWelcomeMailUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.SendPaymentReminderUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.SendRejectionMailUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.ShipBikeUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.StartBikeSubscriptionUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.bike.StartBikeSubscriptionUseCase$Command` | DOMAIN_COMMAND |  | YAML_RULE commands (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.AbortSubscriptionUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.ConfirmSubscriptionUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.SendConfirmationMailUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.SendWelcomeMailUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.SubscribeToNewsletterUseCase` | APPLICATION_SERVICE |  | YAML_RULE use-cases (priority 0) |  |
| `io.miragon.example.application.port.inbound.newsletter.SubscribeToNewsletterUseCase$Command` | DOMAIN_COMMAND |  | YAML_RULE commands (priority 0) |  |
| `io.miragon.example.application.port.outbound.bike.BikeSubscriptionProcess` | OUTBOUND_SERVICE |  | YAML_RULE outbound-ports (priority 0) |  |
| `io.miragon.example.application.port.outbound.bike.BikeSubscriptionRepository` | REPOSITORY |  | YAML_CLASS classes[application.port.outbound.bike.BikeSubscriptionRepository] |  |
| `io.miragon.example.application.port.outbound.newsletter.NewsletterSubscriptionProcess` | OUTBOUND_SERVICE |  | YAML_RULE outbound-ports (priority 0) |  |
| `io.miragon.example.application.port.outbound.newsletter.NewsletterSubscriptionRepository` | REPOSITORY |  | YAML_CLASS classes[application.port.outbound.newsletter.NewsletterSubscriptionRepository] |  |
| `io.miragon.example.application.service.bike.CheckBikeAvailabilityService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via CheckBikeAvailabilityUseCase |  |
| `io.miragon.example.application.service.bike.NotifyBikeCancelationService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via NotifyBikeCancelationUseCase |  |
| `io.miragon.example.application.service.bike.SendBikeConfirmationMailService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendBikeConfirmationMailUseCase |  |
| `io.miragon.example.application.service.bike.SendBikeWelcomeMailService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendBikeWelcomeMailUseCase |  |
| `io.miragon.example.application.service.bike.SendPaymentReminderService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendPaymentReminderUseCase |  |
| `io.miragon.example.application.service.bike.SendRejectionMailService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendRejectionMailUseCase |  |
| `io.miragon.example.application.service.bike.ShipBikeService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via ShipBikeUseCase |  |
| `io.miragon.example.application.service.bike.StartBikeSubscriptionService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via StartBikeSubscriptionUseCase |  |
| `io.miragon.example.application.service.newsletter.AbortSubscriptionService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via AbortSubscriptionUseCase |  |
| `io.miragon.example.application.service.newsletter.ConfirmSubscriptionService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via ConfirmSubscriptionUseCase |  |
| `io.miragon.example.application.service.newsletter.SendConfirmationMailService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendConfirmationMailUseCase |  |
| `io.miragon.example.application.service.newsletter.SendWelcomeMailService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SendWelcomeMailUseCase |  |
| `io.miragon.example.application.service.newsletter.SubscribeToNewsletterService` | APPLICATION_SERVICE |  | HEURISTIC inheritRoleToSubtypes via SubscribeToNewsletterUseCase |  |
| `io.miragon.example.domain.Email` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `io.miragon.example.domain.Name` | VALUE_OBJECT |  | YAML_RULE values (priority 0) |  |
| `io.miragon.example.domain.NewsletterId` | IDENTITY |  | YAML_RULE identities (priority 10) | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `io.miragon.example.domain.NewsletterSubscription` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.NewsletterSubscription] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `io.miragon.example.domain.SubscriptionId` | IDENTITY |  | YAML_RULE identities (priority 10) | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `io.miragon.example.domain.bike.BikeId` | IDENTITY |  | YAML_RULE identities (priority 10) | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `io.miragon.example.domain.bike.BikeSubscription` | AGGREGATE_ROOT |  | YAML_CLASS classes[domain.bike.BikeSubscription] | VALUE_OBJECT (YAML_RULE values (priority 0)) |
| `io.miragon.example.domain.bike.BikeSubscriptionId` | IDENTITY |  | YAML_RULE identities (priority 10) | VALUE_OBJECT (YAML_RULE values (priority 0)) |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| CheckBikeAvailabilityUseCase | WRITE |  | CheckBikeAvailabilityWorker |  | BikeSubscription (W) | table `bike_subscriptions` (W) |  |
| NotifyBikeCancelationUseCase | WRITE |  | NotifyBikeCancelationWorker |  | BikeSubscription (W) | table `bike_subscriptions` (W) |  |
| SendBikeConfirmationMailUseCase | READ |  | SendBikeConfirmationMailWorker |  | BikeSubscription (R) | table `bike_subscriptions` (R) |  |
| SendBikeWelcomeMailUseCase | WRITE |  | SendBikeWelcomeMailWorker |  | BikeSubscription (W) | table `bike_subscriptions` (W) |  |
| SendPaymentReminderUseCase | READ |  | SendPaymentReminderWorker |  | BikeSubscription (R) | table `bike_subscriptions` (R) |  |
| SendRejectionMailUseCase | READ |  | SendRejectionMailWorker |  | BikeSubscription (R) | table `bike_subscriptions` (R) |  |
| ShipBikeUseCase | WRITE |  | ShipBikeWorker |  | BikeSubscription (W) | table `bike_subscriptions` (W) |  |
| StartBikeSubscriptionUseCase | WRITE | StartBikeSubscriptionUseCase.Command | StartBikeSubscriptionController |  | BikeSubscription (W) | table `bike_subscriptions` (W) |  |
| AbortSubscriptionUseCase | WRITE |  | AbortRegistrationWorker |  | NewsletterSubscription (W) | table `newslettersubscriptionentity` (W) |  |
| ConfirmSubscriptionUseCase | WRITE |  | ConfirmSubscriptionController |  | NewsletterSubscription (W) | table `newslettersubscriptionentity` (W) |  |
| SendConfirmationMailUseCase | READ |  | SendConfirmationMailWorker |  | NewsletterSubscription (R) | table `newslettersubscriptionentity` (R) |  |
| SendWelcomeMailUseCase | READ |  | SendWelcomeMailWorker |  | NewsletterSubscription (R) | table `newslettersubscriptionentity` (R) |  |
| SubscribeToNewsletterUseCase | WRITE | SubscribeToNewsletterUseCase.Command | SubscribeToNewsletterController |  | NewsletterSubscription (W) | table `newslettersubscriptionentity` (W) |  |

### Use cases per table

| Endpoint | Use cases |
|---|---|
| `bike_subscriptions` | CheckBikeAvailabilityUseCase, NotifyBikeCancelationUseCase, SendBikeConfirmationMailUseCase, SendBikeWelcomeMailUseCase, SendPaymentReminderUseCase, SendRejectionMailUseCase, ShipBikeUseCase, StartBikeSubscriptionUseCase |
| `newslettersubscriptionentity` | AbortSubscriptionUseCase, ConfirmSubscriptionUseCase, SendConfirmationMailUseCase, SendWelcomeMailUseCase, SubscribeToNewsletterUseCase |

## Processes

BPMN processes of the application: their versions, where they are deployed, and for each element the work type it hands to code and the code that performs it.

### Bike Subscription Signup (`bike-subscription-signup`)

- Leading version: `bpmn/bike-subscription.bpmn`, deployed
- Deployed by: `miragon-training`

| Element | Kind | Work type | Performer | Details |
|---|---|---|---|---|
| Subscription requested (`StartEvent_SubscriptionRequested`) | start-event | – | – | – |
| Check bike availability (`Activity_CheckAvailability`) | service-task | `bike.checkAvailability` | `io.miragon.example.adapter.inbound.zeebe.bike.CheckBikeAvailabilityWorker#handle` – text | – |
| Available? (`Gateway_BikeAvailable`) | gateway-exclusive | – | – | – |
| Send rejection mail (`Activity_SendRejectionMail`) | service-task | `bike.sendRejectionMail` | `io.miragon.example.adapter.inbound.zeebe.bike.SendRejectionMailWorker#handle` – text | – |
| Offer not possible (`EndEvent_OfferNotPossible`) | end-event | – | – | – |
| Send confirmation mail (`Activity_SendConfirmationMail`) | service-task | `bike.sendConfirmationMail` | `io.miragon.example.adapter.inbound.zeebe.bike.SendBikeConfirmationMailWorker#handle` – text | – |
| Wait for first payment (`Activity_WaitForPayment`) | receive-task | – | – | ✉ `Message_PaymentReceived` |
| Every 3 days (`Timer_Every3Days`) | boundary-event (timer) | – | – | ⏱ `PT72H`<br>@ `Activity_WaitForPayment` |
| Remind about payment (`Activity_SendPaymentReminder`) | service-task | `bike.sendPaymentReminder` | `io.miragon.example.adapter.inbound.zeebe.bike.SendPaymentReminderWorker#handle` – text | – |
| Customer reminded (`EndEvent_CustomerReminded`) | end-event | – | – | – |
| Request canceled (`Message_RequestCanceledEvent`) | boundary-event (message) | – | – | ✉ `Message_RequestCanceled`<br>@ `Activity_WaitForPayment` |
| Notify about cancelation (`Activity_NotifyAboutCancelation`) | service-task | `bike.notifyCancelation` | `io.miragon.example.adapter.inbound.zeebe.bike.NotifyBikeCancelationWorker#handle` – text | – |
| Subscription request canceled (`EndEvent_RequestCanceled`) | end-event | – | – | – |
| Ship bike (`Activity_ShipBike`) | service-task | `bike.shipBike` | `io.miragon.example.adapter.inbound.zeebe.bike.ShipBikeWorker#handle` – text | – |
| Bike received (`Activity_WaitForDelivery`) | receive-task | – | – | ✉ `Message_BikeReceived` |
| Send welcome Mail (`Activity_SendWelcomeMail`) | service-task | `bike.sendWelcomeMail` | `io.miragon.example.adapter.inbound.zeebe.bike.SendBikeWelcomeMailWorker#handle` – text | – |
| Subscription active (`EndEvent_SubscriptionActive`) | end-event | – | – | – |

| Message | Element | Sent by | Channel |
|---|---|---|---|
| `Message_PaymentReceived` | `Activity_WaitForPayment` | – | – |
| `Message_RequestCanceled` | `Message_RequestCanceledEvent` | – | – |
| `Message_BikeReceived` | `Activity_WaitForDelivery` | – | – |

| Variable | Read by | Written by |
|---|---|---|
| `subscriptionId` | `Activity_CheckAvailability`<br>`Activity_SendRejectionMail`<br>`Activity_SendConfirmationMail`<br>`Activity_SendPaymentReminder`<br>`Activity_NotifyAboutCancelation`<br>`Activity_ShipBike`<br>`Activity_SendWelcomeMail` | `StartEvent_SubscriptionRequested` |

### newsletter-subscription (`newsletter-subscription`)

- Leading version: `bpmn/newsletter.bpmn`, deployed
- Deployed by: `miragon-training`

| Element | Kind | Work type | Performer | Details |
|---|---|---|---|---|
| Abort registration (`Activity_AbortRegistration`) | service-task | `newsletter.abortRegistration` | `io.miragon.example.adapter.inbound.zeebe.newsletter.AbortRegistrationWorker#handle` – text | – |
| After 3 days (`Timer_After3Days`) | boundary-event (timer) | – | – | ⏱ `PT2M30S`<br>@ `SubProcess_ConfirmSubscription` |
| Registration aborted (`EndEvent_RegistrationAborted`) | end-event | – | – | – |
| Registration completed (`EndEvent_RegistrationCompleted`) | end-event | – | – | – |
| Send Welcome-Mail (`Activity_SendWelcomeMail`) | service-task | `newsletter.sendWelcomeMail` | `io.miragon.example.adapter.inbound.zeebe.newsletter.SendWelcomeMailWorker#handle` – text | – |
| Subscription Confirmation (`SubProcess_ConfirmSubscription`) | sub-process | – | – | – |
| Confirm subscription (`Activity_ConfirmRegistration`) | receive-task | – | – | ✉ `Message_SubscriptionConfirmed` |
| Every day (`Timer_EveryDay`) | boundary-event (timer) | – | – | ⏱ `PT1M`<br>@ `Activity_ConfirmRegistration` |
| Send confirmation mail (`Activity_SendConfirmationMail`) | service-task | `newsletter.sendConfirmationMail` | `io.miragon.example.adapter.inbound.zeebe.newsletter.SendConfirmationMailWorker#handle` – text | – |
| Subscription confirmed (`EndEvent_SubscriptionConfirmed`) | end-event | – | – | – |
| Subscription requested (`StartEvent_RequestReceived`) | start-event | – | – | – |
| Submit newsletter form (`StartEvent_SubmitRegistrationForm`) | start-event | – | – | – |

| Message | Element | Sent by | Channel |
|---|---|---|---|
| `Message_SubscriptionConfirmed` | `Activity_ConfirmRegistration` | – | – |

| Variable | Read by | Written by |
|---|---|---|
| `subscriptionId` | `Activity_SendConfirmationMail` | `StartEvent_RequestReceived`<br>`StartEvent_SubmitRegistrationForm` |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | MESSAGE_WITHOUT_SENDER | DDDLENS-144 Process Bike Subscription Signup waits for message Message_BikeReceived, but no code sends it. |
| WARNING | MESSAGE_WITHOUT_SENDER | DDDLENS-144 Process Bike Subscription Signup waits for message Message_PaymentReceived, but no code sends it. |
| WARNING | MESSAGE_WITHOUT_SENDER | DDDLENS-144 Process Bike Subscription Signup waits for message Message_RequestCanceled, but no code sends it. |
| WARNING | MESSAGE_WITHOUT_SENDER | DDDLENS-144 Process newsletter-subscription waits for message Message_SubscriptionConfirmed, but no code sends it. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Bike Subscription Signup reads variable bikeAvailable, which neither the code nor the model sets. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/miragon-trainings/c8-developer-training-exercises @ `ea8fc7c042d51490091cc29178224143845bf498`
- 74 source file(s) compiled, 0 skipped, 0 type(s) not available

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `technicalPackages` | 1 | `adapter.process.config..` |
| `adapterGroups` | 2 | `BikeSubscriptionPersistenceAdapter → BikeSubscription`, `NewsletterSubscriptionPersistenceAdapter → NewsletterSubscription` |
