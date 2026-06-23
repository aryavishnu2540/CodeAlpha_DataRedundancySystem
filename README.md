# Data Redundancy Removal System

A cloud-native data validation system built during the CodeAlpha Cloud Computing Internship. 

## Features
- **Validation Mechanism:** Intercepts incoming data payloads via REST API endpoints.
- **Redundancy Classification:** Evaluates records against live data in the cloud database to classify entries as either unique or redundant.
- **Cloud Database Integration:** Connects seamlessly to a remote Azure PostgreSQL Flexible Server.

## Tech Stack
- **Backend Framework:** Java Spring Boot
- **Database:** Microsoft Azure Database for PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **API Testing:** Postman Desktop Agent