# Restriction Management System

## Full Clean

```bash
1. Konténerek és a Compose által épített image-ek törlése
docker compose down --rmi local --remove-orphans

2. Maven build teljes újrafuttatása
./mvnw clean package -DskipTests

3. Docker image-ek újraépítése cache nélkül
docker compose build --no-cache

4. Minden service indítása
docker compose up -d

5. Logok ellenőrzése
docker compose logs -f api-gateway auth-service

6. Multiple commands
mvn clean package -DskipTests && docker compose build --no-cache && docker compose up -d --force-recreate
```

## Docker
```bash
docker compose logs --tail=100 api-gateway

# Ellenőrizzük a tárhelyhasználatot
docker system df

# Töröljük a nem használt build cache-t
docker builder prune -a
```
#### Dockerfile:
Single-stage build
- Egyetlen FROM utasítás van a Dockerfile-ban.
- A mi példánkban a Maven lokálisan elkészíti a JAR-t.
- A Docker bemásolja a JAR-t a Java runtime image-be.
  Forráskód → lokális Maven build → JAR → Docker image

Multi-stage build
- Több FROM utasítás van a Dockerfile-ban.
- Builder stage: a Maven elkészíti a JAR-t a Dockeren belül.
- Runner stage: átveszi a JAR-t a buildertől.
- A végleges image nem tartalmazza a Mavent és a forráskódot.
  Forráskód → Docker builder → JAR → Docker runner

A multi-stage előnye, hogy nem szükséges lokálisan Maven és JDK, a buildkörnyezet izolált és reprodukálható.

## Curl
```bash
curl -i -X POST http://localhost:4005/api/v1/auth/register \
-H "Content-Type: application/json" \
-d '{"email":"gateway-test2@test.com","password":"Test12345!"}'
```

### Curl - Docker
```bash
docker run --rm --network container:api-gateway \
curlimages/curl:latest -i \
-X POST http://auth-service:4006/api/v1/auth/login \
-H "Content-Type: application/json" \
-d '{"email":"direct-test@test.com","password":"Test12345!"}'
```

### Maven - JDK

```bash
# Ellenőrizd a Maven által használt Java-verziót:
mvn -version

# Nézd meg a telepített JDK-kat Macen:
/usr/libexec/java_home -V

# Ha a Java 25 telepítve van, állítsd be:
export JAVA_HOME=$(/usr/libexec/java_home -v 25)
export PATH="$JAVA_HOME/bin:$PATH"

# Ellenőrizd újra, majd buildelj:
mvn -version
mvn clean package
```