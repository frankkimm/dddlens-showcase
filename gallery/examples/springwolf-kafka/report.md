# Assignment report

## Summary

| DDD role / Hexagonal role | Count |
|---|---:|
| ERROR | 0 |
| WARNING | 0 |
| INFO | 1 |
| Source files | 31 |
| Lines of code (without blank lines) | 1040 |
| Largest classes (lines) | `io.github.springwolf.examples.kafka.configuration.ProtobufModelConverter` (154), `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener` (77), `io.github.springwolf.examples.kafka.producers.NestedProducer` (75), `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher` (61), `io.github.springwolf.examples.kafka.consumers.StringConsumer` (44) |

## Types and roles

| Type | DDD role | Hexagonal role | Source | Overruled |
|---|---|---|---|---|

## Use cases

Everything each use case touches; one diagram per use case in use-cases/. Use cases touching several parts are marked bold.

| Use case | Kind | Input | Callers | Parts | Aggregates | Endpoints | Open ends |
|---|---|---|---|---|---|---|---|
| AvroConsumer | UNKNOWN |  |  |  |  |  |  |
| BeanRefConsumer | UNKNOWN |  |  |  |  |  |  |
| DiscriminatorConsumer | UNKNOWN |  |  |  |  |  |  |
| ExampleClassLevelKafkaListener | UNKNOWN |  |  |  |  |  |  |
| ExampleConsumer | UNKNOWN |  |  |  |  |  |  |
| IntegerConsumer | UNKNOWN |  |  |  |  |  |  |
| NoPayloadUsedConsumer | UNKNOWN |  |  |  |  |  |  |
| ProtobufConsumer | UNKNOWN |  |  |  |  |  |  |
| RequiredAndNullableConsumer | UNKNOWN |  |  |  |  |  |  |
| StringConsumer | UNKNOWN |  |  |  |  |  |  |
| XmlConsumer | UNKNOWN |  |  |  |  |  |  |
| YamlConsumer | UNKNOWN |  |  |  |  |  |  |

## Channels

Message channels the application sends to or receives from, with the key of the configuration that names them and its values per profile.

| Channel | Technology | Direction | Class | Key | Values per profile | Target | Distribution | Basis |
|---|---|---|---|---|---|---|---|---|
| `another-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ExampleConsumer#receiveAnotherPayloadBatched` | – | – | – | – | code |
| `avro-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.AvroConsumer#receiveExampleAvroPayload` | – | – | – | – | code |
| `bean-ref-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.BeanRefConsumer#listen` | – | – | – | – | code |
| `example-producer-topic` | kafka | sends | `io.github.springwolf.examples.kafka.producers.AnotherProducer#sendMessage` | – | – | – | – | code |
| `example-producer-topic` | kafka | sends | `io.github.springwolf.examples.kafka.producers.NestedProducer#sendMessage` | – | – | – | – | code |
| `example-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ExampleConsumer#receiveExamplePayload` | – | – | – | – | code |
| `integer-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.IntegerConsumer#receiveIntegerPayload` | – | – | – | – | code |
| `multi-payload-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener#receiveAnotherPayload` | – | – | – | – | code |
| `multi-payload-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener#receiveExamplePayload` | – | – | – | – | code |
| `multi-payload-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener#receiveMonetaryAmount` | – | – | – | – | code |
| `no-payload-used-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.NoPayloadUsedConsumer#receiveExamplePayload` | – | – | – | – | code |
| `nullable-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.RequiredAndNullableConsumer#receiveNullablePayload` | – | – | – | – | code |
| `protobuf-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.ProtobufConsumer#receiveExampleProtobufPayload` | – | – | – | – | code |
| `string-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.StringConsumer#receiveStringPayload` | – | – | – | – | code |
| `vehicle-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.DiscriminatorConsumer#receiveExamplePayload` | – | – | – | – | code |
| `xml-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.XmlConsumer#receiveExamplePayload` | – | – | – | – | code |
| `yaml-topic` | kafka | receives | `io.github.springwolf.examples.kafka.consumers.YamlConsumer#receiveExamplePayload` | – | – | – | – | code |

## Findings

| Severity | Category | Message |
|---|---|---|
| INFO | NO_ROLES_AT_ALL | DDDLENS-110 No type has a role; no diagram is rendered. |


## Basis

- Classes from: sources compiled by dddlens (sources requested)
- Repository: https://github.com/springwolf/springwolf-core @ `95a3962e28b48e6b88a7f02f23de2669e3477e83`
- 31 source file(s) compiled, 0 skipped, 18 type(s) not available
- Lombok 1.18.48: generated members through its agent

### Not available from sources

These types are referred to but exist neither in the project nor in a dependency; they are probably generated during the build. No role rests on them.

| Type | Referred to by |
|---|---|
| `AnotherPayloadAvroDto` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer` |
| `AsyncApiPayload` | `io.github.springwolf.examples.kafka.consumers.StringConsumer` |
| `AsyncListener` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer` |
| `AsyncMessage` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer` |
| `AsyncOperation` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer`, `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `AsyncPublisher` | `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `ExamplePayloadProtobufDto` | `io.github.springwolf.examples.kafka.consumers.ProtobufConsumer` |
| `KafkaAsyncChannelBinding` | `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener` |
| `KafkaAsyncOperationBinding` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener`, `io.github.springwolf.examples.kafka.consumers.RequiredAndNullableConsumer`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer`, `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `SpringwolfConfigProperties` | `io.github.springwolf.examples.kafka.configuration.ProtobufConfiguration` |
| `SpringwolfKafkaTemplateFromProperties` | `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher` |
| `SpringwolfKafkaTemplateProvider` | `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher` |
| `StandaloneConfiguration` | `io.github.springwolf.examples.kafka.configuration.ProtobufConfiguration` |
| `io.github.springwolf.asyncapi` | `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `io.github.springwolf.bindings` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener`, `io.github.springwolf.examples.kafka.consumers.RequiredAndNullableConsumer`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer`, `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `io.github.springwolf.core` | `io.github.springwolf.examples.kafka.configuration.ProtobufConfiguration`, `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ExampleClassLevelKafkaListener`, `io.github.springwolf.examples.kafka.consumers.StringConsumer`, `io.github.springwolf.examples.kafka.consumers.XmlConsumer`, `io.github.springwolf.examples.kafka.consumers.YamlConsumer`, `io.github.springwolf.examples.kafka.producers.AnotherProducer`, `io.github.springwolf.examples.kafka.producers.NestedProducer` |
| `io.github.springwolf.examples.kafka.dto` | `io.github.springwolf.examples.kafka.consumers.AvroConsumer`, `io.github.springwolf.examples.kafka.consumers.ProtobufConsumer` |
| `io.github.springwolf.plugins` | `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher` |

### Methods that could not be compiled (no calls)

- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#<init>`
- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#createAvroKafkaTemplate`
- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#createProtobufKafkaTemplate`
- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#customize`
- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#get`
- `io.github.springwolf.examples.kafka.configuration.CustomSpringwolfKafkaPublisher#isPresent`
- `io.github.springwolf.examples.kafka.configuration.ProtobufConfiguration#protobufModelConverter`
- `io.github.springwolf.examples.kafka.consumers.AvroConsumer#receiveExampleAvroPayload`
- `io.github.springwolf.examples.kafka.consumers.ProtobufConsumer#receiveExampleProtobufPayload`

### Dependencies that could not be resolved

- `io.github.springwolf:springwolf-asyncapi (Gradle project :springwolf-asyncapi outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-bindings (Gradle project :springwolf-bindings outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-core (Gradle project :springwolf-core outside the analysed folder without a known version)`
- `io.github.springwolf:springwolf-kafka (Gradle project :springwolf-plugins:springwolf-kafka outside the analysed folder without a known version)`
- `org.javamoney:moneta:jar:1.4.5`
- `org.jetbrains.kotlin:kotlin-stdlib-common:jar:2.4.21`
