# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| ERROR | 0 |
| WARNING | 0 |
| INFO | 1 |
| Source files | 9 |
| Lines of code (without blank lines) | 353 |
| Largest classes (lines) | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer` (122), `io.github.springwolf.examples.amqp.configuration.RabbitConfiguration` (60), `io.github.springwolf.examples.amqp.configuration.RabbitMqReadinessVerifier` (39), `io.github.springwolf.examples.amqp.AmqpConstants` (34), `io.github.springwolf.examples.amqp.producers.AnotherProducer` (28) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| ExampleConsumer | UNKNOWN |  |  |  |  |  |  |

## Channels

Message channels the application sends to or receives from, with the key of the configuration that names them and its values per profile.

| Channel | Technology | Direction | Class | Key | Values per profile | Target | Distribution | Basis |
|---|---|---|---|---|---|---|---|---|
| `CRUD-topic-exchange-1` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#bindingsUpdate` | – | – | `CRUD-topic-exchange-1 / queue-update` | default: to every subscription | code |
| `CRUD-topic-exchange-2` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#bindingsRead` | – | – | `CRUD-topic-exchange-2 / queue-read` | default: to every subscription | code |
| `another-queue` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#receiveAnotherPayload` | – | – | – | – | code |
| `example-queue` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#receiveExamplePayload` | – | – | – | – | code |
| `example-topic-exchange` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#bindingsExample` | – | – | `example-topic-exchange / example-bindings-queue` | default: to every subscription | code |
| `example-topic-exchange` | rabbit | sends | `io.github.springwolf.examples.amqp.producers.AnotherProducer#sendMessage` | – | – | – | – | code |
| `multi-payload-queue` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#bindingsBeanExample` | – | – | – | – | code |
| `queue-create` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#queuesToDeclareCreate` | – | – | – | – | code |
| `queue-delete` | rabbit | receives | `io.github.springwolf.examples.amqp.consumers.ExampleConsumer#queuesToDeclareDelete` | – | – | – | – | code |

## Findings

| Severity | Category | Message |
|---|---|---|
| INFO | NO_ROLES_AT_ALL | DDDLENS-110 No type has a role; no diagram is rendered. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/springwolf/springwolf-core @ `95a3962e28b48e6b88a7f02f23de2669e3477e83`
- 9 source file(s) compiled, 0 skipped, 5 type(s) not available
- Lombok 1.18.48: generated members through its agent

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AmqpAsyncOperationBinding` | `io.github.springwolf.examples.amqp.producers.AnotherProducer` |
| `AsyncOperation` | `io.github.springwolf.examples.amqp.producers.AnotherProducer` |
| `AsyncPublisher` | `io.github.springwolf.examples.amqp.producers.AnotherProducer` |
| `io.github.springwolf.bindings` | `io.github.springwolf.examples.amqp.producers.AnotherProducer` |
| `io.github.springwolf.core` | `io.github.springwolf.examples.amqp.producers.AnotherProducer` |

### Dependencies that could not be resolved

- `io.github.springwolf:springwolf-amqp (Gradle project :springwolf-plugins:springwolf-amqp outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-asyncapi (Gradle project :springwolf-asyncapi outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-bindings (Gradle project :springwolf-bindings outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-core (Gradle project :springwolf-core outside the analysed folder without a known version)`
