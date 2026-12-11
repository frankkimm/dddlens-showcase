# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| ERROR | 0 |
| WARNING | 0 |
| INFO | 1 |
| Source files | 6 |
| Lines of code (without blank lines) | 127 |
| Largest classes (lines) | `io.github.springwolf.examples.jms.producers.AnotherProducer` (28), `io.github.springwolf.examples.jms.consumers.ExampleConsumer` (27), `io.github.springwolf.examples.jms.dtos.ExamplePayloadDto` (27), `io.github.springwolf.examples.jms.dtos.AnotherPayloadDto` (18), `io.github.springwolf.examples.jms.config.ConverterConfig` (17) |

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
| `another-queue` | jms | receives | `io.github.springwolf.examples.jms.consumers.ExampleConsumer#receiveAnotherPayload` | – | – | – | – | code |
| `another-queue` | jms | sends | `io.github.springwolf.examples.jms.producers.AnotherProducer#sendMessage` | – | – | – | – | code |
| `example-queue` | jms | receives | `io.github.springwolf.examples.jms.consumers.ExampleConsumer#receiveExamplePayload` | – | – | – | – | code |

## Findings

| Severity | Category | Message |
|---|---|---|
| INFO | NO_ROLES_AT_ALL | DDDLENS-110 No type has a role; no diagram is rendered. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/springwolf/springwolf-core @ `95a3962e28b48e6b88a7f02f23de2669e3477e83`
- 6 source file(s) compiled, 0 skipped, 6 type(s) not available
- Lombok 1.18.48: generated members through its agent

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AsyncGenericOperationBinding` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |
| `AsyncOperation` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |
| `AsyncPublisher` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |
| `JmsAsyncOperationBinding` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |
| `io.github.springwolf.bindings` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |
| `io.github.springwolf.core` | `io.github.springwolf.examples.jms.producers.AnotherProducer` |

### Dependencies that could not be resolved

- `io.github.springwolf:springwolf-asyncapi (Gradle project :springwolf-asyncapi outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-bindings (Gradle project :springwolf-bindings outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-core (Gradle project :springwolf-core outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-jms (Gradle project :springwolf-plugins:springwolf-jms outside the analysed folder without a known version)`

## Conventions

| Convention | Decided | Examples |
|---|---|---|
| `technicalPackages` | 1 | `config..` |
