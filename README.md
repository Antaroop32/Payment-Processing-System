# Payment-Processing-System

# What is it? 

# The system will allow customers to initiate payments, merchants to receive payments, and users to track transaction status, request refunds and receive notifications.

# Technology stack 

### .Java 21
### .Spring Boot 4.x
### .Postgres
### .Spring Data JPA/Hibernate
### kafka

## Payment Flow diagram 

```mermaid
flowchart TD
    client("Client") --> api("API Gateway")

    api --> users("User Service · Spring Boot")
    api --> payments("Payment Service · Spring Boot")
    api --> merchants("Merchant Service · Spring Boot")

    users --- userDB[("Postgres")]
    payments --- paymentDB[("Postgres")]
    merchants --- merchantDB[("Postgres")]

    payments ---> kafka("Apache Kafka · Asynchronous payment events")

    kafka --- bank("Gateway Service · Mock Bank")
    kafka --- ledger("Ledger Service · Debit service")
    kafka --- fraud("Fraud Service · Risk validation")
    kafka ---- notify("Notification Service")
    kafka ---- refund("Refund Service")

    notify ~~~ infra["AWS · Docker · Monitoring · CI/CD"]
    refund ~~~ infra

    classDef app fill:#EEF3FF,stroke:#9EBBF3,stroke-width:2px,color:#19202B
    classDef db fill:#F3EDFF,stroke:#B9A9E8,stroke-width:2px,color:#19202B
    class client,api,users,payments,merchants,kafka,bank,ledger,fraud,notify,refund,infra app
    class userDB,paymentDB,merchantDB db
```



