# Kafka Transaction Monitor

Java 17 / Spring Boot demo that publishes synthetic transaction events to Apache Kafka, consumes them asynchronously, applies a transparent sample amount rule, and stores the results in H2.

## Flow
REST API -> Kafka topic `transactions` -> consumer -> demo review rule -> H2 -> REST query.

## Run
```bash
docker compose up -d
mvn spring-boot:run
```

Publish an event:
```bash
curl -X POST http://localhost:8080/api/transactions -H 'Content-Type: application/json' -d '{"customerId":"demo-100","amount":6200,"currency":"USD"}'
```

List processed events:
```bash
curl http://localhost:8080/api/transactions
```

The sample rule flags amounts greater than or equal to $5,000. This is not a fraud model or compliance decision. Override Kafka with `KAFKA_BOOTSTRAP_SERVERS`.

Next enhancements: schema registry/Avro, idempotency, retries and dead-letter topics, configurable rules, PostgreSQL, metrics, and a React dashboard.

**Disclaimer:** Synthetic data only. Not a payment processor, fraud engine, or production financial system.