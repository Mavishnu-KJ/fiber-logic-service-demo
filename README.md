# Verizon Fiber Logic Service (Complete Demo)

Spring Boot 3.5.9 project matching the framed TCS project story.

## Included
- REST API for fiber route calculation with business rules
- Optimistic locking (`@Version`)
- Redis caching
- Kafka Producer + Consumer
- Spring Batch nightly job (RepositoryItemReader → Processor → Writer)
- Resilience4j Retry
- H2 for easy local run (swap to Oracle RDS in real)

## Run locally
```bash
mvn spring-boot:run
```

## Test
```http
POST http://localhost:8081/api/v1/fiber/routes
Content-Type: application/json

{
  "sourceSiteId": "SITE-100",
  "destinationSiteId": "SITE-250",
  "requiredBandwidthMbps": 1000,
  "requireRedundancy": true
}
```

Kafka topics used:
- Consumes: `site-audit-completed`
- Produces: `fiber-route-calculated`

Batch job name: `nightlyFiberAuditJob`
