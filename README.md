# Test task for SPRIBE
**Author: Oleksandr Pavloshchuk**<br>  
_Started: August 27, 2025_<br>
_Finished: in progress_<br>

See code comments for details on design decisions.

### Tech Stack
* PostgreSQL (I used its custom SQL here)
* Docker, Docker compose
* Spring Boot
  * Netty (I do not use Tomcat because of blocking processing)
  * Data JDBC (I do not use JPA because of powerful access to native SQL; It's better to migrate to R2DBC in the future.)  
  * Scheduling + cron format
  * REST
  * Swagger
* Liquibase
* JUnit5
* Mockito
* JaCoCo
* curl + BASH for endpoints testing

### TODO / Roadmap:
1. 👍️ Mock external payment system, which writes payments into log.
2. 👍️ Sorting by one field and pagination (LIMIT :limit OFFSET :offset) in list og available units.
3. 👍️ Deletion of non-payed bookings by schedule (@Schedule).
4. 👍️ Moving schedule interval and toll percent into configuration and returning is by BusinessContextService (moved to configuration application.yaml)
5. 👍️ Invoking Swagger.
6. 👍️ Writing unit tests. Skipping controllers for a while and created only for one repository. 
7. Adding Redis support (in separate container).

### How to Run
```bash

cd docker
docker compose up -d
./mvnw spring-boot:run
Swagger UI will be available at: http://localhost:8080/swagger-ui.html
```

### Endpoint testing sample
```bash

#!/bin/bash

set -x

JSON=$(printf '{"userName": "%s", "unitName":"%s", "started":"%s", "ended":"%s"}' "$1" "$2" "$3" "$4")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/booking
```