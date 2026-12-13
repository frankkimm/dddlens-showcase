# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| AGGREGATE_ROOT | 5 |
| ENTITY | 1 |
| REPOSITORY | 5 |
| APPLICATION_SERVICE | 4 |
| ERROR | 0 |
| WARNING | 6 |
| INFO | 27 |
| Source files | 34 |
| Lines of code (without blank lines) | 1346 |
| Largest classes (lines) | `io.camunda.demo.model.Order` (142), `io.camunda.demo.model.Customer` (133), `io.camunda.demo.services.OrderDatabaseService` (126), `io.camunda.demo.model.Robot` (116), `io.camunda.demo.model.OrderItem` (79) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|
| `io.camunda.demo.model.Customer` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Customer] |  |
| `io.camunda.demo.model.KnowledgeBaseEntry` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.KnowledgeBaseEntry] |  |
| `io.camunda.demo.model.Order` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Order] |  |
| `io.camunda.demo.model.OrderItem` | ENTITY |  | YAML_CLASS classes[model.OrderItem] |  |
| `io.camunda.demo.model.Robot` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Robot] |  |
| `io.camunda.demo.model.Upgrade` | AGGREGATE_ROOT |  | YAML_CLASS classes[model.Upgrade] |  |
| `io.camunda.demo.repositories.CustomerRepository` | REPOSITORY |  | YAML_CLASS classes[repositories.CustomerRepository] |  |
| `io.camunda.demo.repositories.KnowledgeBaseRepository` | REPOSITORY |  | YAML_CLASS classes[repositories.KnowledgeBaseRepository] |  |
| `io.camunda.demo.repositories.OrderRepository` | REPOSITORY |  | YAML_CLASS classes[repositories.OrderRepository] |  |
| `io.camunda.demo.repositories.RobotRepository` | REPOSITORY |  | YAML_CLASS classes[repositories.RobotRepository] |  |
| `io.camunda.demo.repositories.UpgradeRepository` | REPOSITORY |  | YAML_CLASS classes[repositories.UpgradeRepository] |  |
| `io.camunda.demo.services.CustomerDatabaseService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `io.camunda.demo.services.KnowledgeBaseService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `io.camunda.demo.services.OrderDatabaseService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |
| `io.camunda.demo.services.ProductCatalogService` | APPLICATION_SERVICE |  | CONVENTION profileRules:layered |  |

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| CustomerDatabaseService | READ |  | LoadCustomerDataWorker |  | Customer (R) |  | CustomerRepository (port without adapter) |
| KnowledgeBaseService | READ |  | KnowledgeBaseWorker |  | KnowledgeBaseEntry (R) |  | KnowledgeBaseRepository (port without adapter) |
| OrderDatabaseService | WRITE |  | ChargePaymentMethodWorker, CreateOrderWorker, PrepareShippingWorker |  | Customer (R), Order (W), Robot (R), Upgrade (R) |  | CustomerRepository (port without adapter), OrderRepository (port without adapter), RobotRepository (port without adapter), UpgradeRepository (port without adapter) |
| ProductCatalogService | READ |  | LoadProductCatalogWorker |  | Robot (R), Upgrade (R) |  | RobotRepository (port without adapter), UpgradeRepository (port without adapter) |

## Processes

BPMN processes of the application: their versions, where they are deployed, and for each element the work type it hands to code and the code that performs it.

### Customer support agent (`customer-support-agent-process`)

- Leading version: `bpmn/customer-support-agent.bpmn`, deployed
- Deployed by: `ccon-cpt-demo`

| Element | Kind | Work type | Performer | Details |
|---|---|---|---|---|
| Customer support agent (`customer-support-agent`) | sub-process | `io.camunda.agenticai:aiagent-job-worker:1` | – | – |
| Load customer data (`load-customer-data`) | service-task | `load-customer-data` | `io.camunda.demo.workers.LoadCustomerDataWorker#loadCustomerData` – text | – |
| Load product catalog (`load-product-catalog`) | service-task | `load-product-catalog` | `io.camunda.demo.workers.LoadProductCatalogWorker#loadProductCatalog` – text | – |
| Search knowledge base (`search-knowledge-base`) | service-task | `search-knowledge-base` | `io.camunda.demo.workers.KnowledgeBaseWorker#searchKnowledgeBase` – text | – |
| Human escalation (`Event_08njjqe`) | intermediate-throw-event (escalation) | – | – | – |
| Send agent reply (`send-agent-reply`) | service-task | `send-chat-message` | – | – |
| User message received (`user-message-received`) | intermediate-catch-event (message) | – | – | ✉ `user-message` |
| Inform user about escalation (`inform-user-about-escalation`) | service-task | `send-chat-message` | – | – |
| Calculate discount (`calculate-discount`) | business-rule-task | – | – | DMN `discount` |
| Order items (`order-items`) | call-activity | – | – | → `order-process` |
| New conversation (`StartEvent_1`) | start-event | – | – | – |
| Human escalation (`Event_0awr7ai`) | boundary-event (escalation) | – | – | @ `customer-support-agent` |
| Agent error (`Event_0wq1cjd`) | boundary-event (error) | – | – | ⚡ `AGENT_ERROR`<br>@ `customer-support-agent` |
| After 15 minutes (`Event_0nnnt3i`) | boundary-event (timer) | – | – | ⏱ `PT15M`<br>@ `customer-support-agent` |
| Analyse conversation (`analyze-conversation`) | service-task | `io.camunda.agenticai:aiagent:1` | – | – |
| Gateway_0beapgz (`Gateway_0beapgz`) | gateway-exclusive | – | – | – |
| Conversation ended (`Event_0flsbgi`) | end-event | – | – | – |
| Report error to user (`report-error-to-user`) | service-task | `send-chat-message` | – | – |
| Human intervention (`human-intervention`) | user-task | – | – | – |
| Review conversation (`review-conversation`) | user-task | – | – | – |
| Gateway_0v9d8eg (`Gateway_0v9d8eg`) | gateway-exclusive | – | – | – |
| Human escalation (`human-escalation`) | user-task | – | – | – |

| Message | Element | Sent by | Channel |
|---|---|---|---|
| `user-message` | `user-message-received` | – | – |

| Error | Element | Thrown by |
|---|---|---|
| `AGENT_ERROR` | `Event_0wq1cjd` | – |

| Variable | Read by | Written by |
|---|---|---|
| `agent_context` | – | `StartEvent_1` |
| `city` | `order-items` | – |
| `conversation` | `analyze-conversation` | `send-agent-reply`<br>`user-message-received`<br>`StartEvent_1` |
| `conversationId` | `human-intervention`<br>`review-conversation`<br>`human-escalation` | `StartEvent_1` |
| `conversation_summary` | `human-intervention`<br>`review-conversation`<br>`human-escalation` | – |
| `country` | `order-items` | – |
| `customerId` | `order-items` | – |
| `customer_support_agent` | `analyze-conversation` | `customer-support-agent`<br>`Event_0awr7ai`<br>`Event_0wq1cjd`<br>`Event_0nnnt3i` |
| `final_judge_agent` | `analyze-conversation` | – |
| `items` | `order-items` | – |
| `orderItems` | `order-items` | – |
| `paymentAmount` | `order-items` | – |
| `properties` | `order-items` | – |
| `quantity` | `order-items` | – |
| `recommendation` | `human-intervention`<br>`review-conversation`<br>`human-escalation` | – |
| `robotId` | `order-items` | – |
| `shipmentAddress` | `order-items` | – |
| `street` | `order-items` | – |
| `toolCall` | `load-customer-data`<br>`search-knowledge-base`<br>`send-agent-reply`<br>`inform-user-about-escalation`<br>`calculate-discount`<br>`order-items` | – |
| `toolCallResult` | – | `load-customer-data`<br>`load-product-catalog`<br>`search-knowledge-base`<br>`user-message-received`<br>`calculate-discount`<br>`order-items` |
| `type` | `order-items` | – |
| `upgradeId` | `order-items` | – |
| `userName` | `customer-support-agent` | `StartEvent_1` |
| `userRequest` | `customer-support-agent` | `StartEvent_1` |

### Order Process (`order-process`)

- Leading version: `bpmn/order-process.bpmn`, deployed
- Deployed by: `ccon-cpt-demo`

| Element | Kind | Work type | Performer | Details |
|---|---|---|---|---|
| New order (`StartEvent_1`) | start-event | – | – | – |
| Order placed (`Event_1snhrfw`) | end-event | – | – | – |
| Create order (`Activity_0vwnn4s`) | service-task | `create-order` | `io.camunda.demo.workers.CreateOrderWorker#createOrder` – text | – |
| Charge payment method (`Activity_0bb6x6r`) | service-task | `charge-payment-method` | `io.camunda.demo.workers.ChargePaymentMethodWorker#chargePaymentMethod` – text | – |
| Prepare shipping (`Activity_0kfsyd9`) | service-task | `prepare-shipping` | `io.camunda.demo.workers.PrepareShippingWorker#prepareShipping` – text | – |

## Findings

| Severity | Category | Message |
|---|---|---|
| WARNING | PROCESS_STEP_WITHOUT_CODE | DDDLENS-140 Step Analyse conversation of process Customer support agent has the work type io.camunda.agenticai:aiagent:1, but no code performs it. |
| WARNING | PROCESS_STEP_WITHOUT_CODE | DDDLENS-140 Step Customer support agent of process Customer support agent has the work type io.camunda.agenticai:aiagent-job-worker:1, but no code performs it. |
| WARNING | PROCESS_STEP_WITHOUT_CODE | DDDLENS-140 Step Inform user about escalation of process Customer support agent has the work type send-chat-message, but no code performs it. |
| WARNING | PROCESS_STEP_WITHOUT_CODE | DDDLENS-140 Step Report error to user of process Customer support agent has the work type send-chat-message, but no code performs it. |
| WARNING | PROCESS_STEP_WITHOUT_CODE | DDDLENS-140 Step Send agent reply of process Customer support agent has the work type send-chat-message, but no code performs it. |
| WARNING | MESSAGE_WITHOUT_SENDER | DDDLENS-144 Process Customer support agent waits for message user-message, but no code sends it. |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case CustomerDatabaseService: the chain ends at CustomerRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case KnowledgeBaseService: the chain ends at KnowledgeBaseRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case OrderDatabaseService: the chain ends at CustomerRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case OrderDatabaseService: the chain ends at OrderRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case OrderDatabaseService: the chain ends at RobotRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case OrderDatabaseService: the chain ends at UpgradeRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case ProductCatalogService: the chain ends at RobotRepository (port without adapter). |
| INFO | USE_CASE_CHAIN_OPEN | DDDLENS-117 Use case ProductCatalogService: the chain ends at UpgradeRepository (port without adapter). |
| INFO | PROCESS_ERROR_UNUSED | DDDLENS-145 Process Customer support agent declares error AGENT_ERROR, but no code throws it. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable city, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable conversation_outcome, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable conversation_summary, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable country, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable customerId, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable final_judge_agent, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable items, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable orderItems, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable paymentAmount, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable properties, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable quantity, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable recommendation, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable robotId, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable shipmentAddress, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable street, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable toolCall, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable type, which neither the code nor the model sets. |
| INFO | PROCESS_VARIABLE_UNSET | DDDLENS-148 Process Customer support agent reads variable upgradeId, which neither the code nor the model sets. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/saig0/ccon-2026-cpt-demo @ `8ad8f15798ecc64bd695a17d9519ba548b9a18a0`
- 34 source file(s) compiled, 0 skipped, 0 type(s) not available

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `profileRules` | 4 | `CustomerDatabaseService`, `KnowledgeBaseService`, `OrderDatabaseService`, `ProductCatalogService` |
