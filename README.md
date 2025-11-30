
# PayTabs Payment Processing System – Java Spring Boot POC

This project is a fully implemented Payment Processing Proof-of-Concept (POC) designed 
as part of the PayTabs hiring assignment. It simulates a simplified two-tier banking 
architecture where **System 1** receives card transactions and **System 2** performs the 
actual authentication and balance updates.

## How to run locally
1. Install JDK 17+ and Maven
2. Run: `mvn spring-boot:run`
3. App will start on http://localhost:8080
4. H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:paytabsdb)

## Seeded credentials & cards
- Admin: admin@paytabs.com / adminpass (ROLE_ADMIN)
- Customer: alice@customer.com / custpass (ROLE_CUSTOMER)
- Visa card (accepted): 4123456789012345 PIN 1234 balance 1000.00
- Non-Visa (declined): 5123456789012345 PIN 2222 balance 500.00
