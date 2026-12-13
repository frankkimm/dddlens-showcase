# Analysis of springwolf-kafka

## Summary

| | |
|---|---|
| Application | springwolf-kafka unspecified |
| dddlens | 0.3.0-SNAPSHOT |
| Status | partial |
| Profile | hexagonal (determined) |
| Base package | `io.github.springwolf.examples.kafka` |
| Types in scope | 0 |
| with a role from the proposal | 0 |
| with a role from the code | 0 |
| without a role (open) | 0 |
| Files written | `dddlens.proposed.yaml`, `analysis-report.md`, `analysis.json` |

## Profiles

| Profile | Score | Coverage | Characteristics |
|---|---|---|---|
| hexagonal | 0.00 | 0.00 | framework-free domain (mandatory, not fulfilled): no domain package<br>aggregate (mandatory, not fulfilled): 0 domain types with an identity held by no other<br>ports (mandatory, not fulfilled): 0 port interfaces outside the adapters |
| hexagonal-application | 0.00 | 0.00 | ports in both directions (mandatory, not fulfilled): 0 inbound and 0 outbound ports<br>adapters (mandatory, not fulfilled): 0 types in the adapter packages<br>no aggregate (mandatory, fulfilled): 0 domain types with an identity held by no other |
| layered | 0.00 | 0.00 | persistence entities (mandatory, not fulfilled): 0 types with a persistence annotation<br>no own domain layer (mandatory, fulfilled): the entities serve as domain model<br>repositories (mandatory, not fulfilled): 0 repositories |

Reason: No profile reaches 0.60 with a lead of 0.05; the best one applies, but only candidates with high confidence were taken over.

## Rules

none

## Single assignments

none

## Scope and adapters

- Scope: 
- Roles inherited by implementations: no
- Adapter section: none
- Ignored packages: none

## Partitioning

No bounded contexts proposed: cut by layers first

## Open

Types without a role: none

Findings of the self-check:
- INFO DDDLENS-110 No type has a role; no diagram is rendered.

## Deviations

Agreement with the existing configuration: 100.0 % (0 of 0 types).

## Next steps

- Check the rules and single assignments marked uncertain and the open types.
- No writing use case was found; set diagrams.allUseCases: true to draw sequences of reading use cases too.
- Topic diagrams and flows (diagrams.topics, diagrams.aggregateFlows) are not proposed.
- Groups of outbound adapters (adapters.out.groups) are not proposed.
- Title and language of the output (output.title, output.language) are not proposed.
- Read and write relations (readsFrom, writesTo, projectionOf) are proposed only where the code shows them.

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
