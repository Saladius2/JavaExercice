# OrderHub - Formation Jours 1-3

## Démarrage

```bash
git checkout day1-start  # ou day1-end, day2-start, day2-end, day3-start, day3-end

# build
./mvnw -f orderhub/pom.xml test

# jour 1-2 (monolithe)
./mvnw -pl orderhub/orderhub-monolith spring-boot:run
```

## Ports

| Service | Port |
|---|---:|
| orderhub-monolith | 8080 |
