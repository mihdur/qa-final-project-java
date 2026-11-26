# QA Final Project Java

https://github.com/USERNAME/qa-final-project-java/actions/workflows/ci.yml/badge.svg

## Descriere

Acest proiect demonstreaza configurarea completa a unui proiect de QA Automation folosind:

- GitHub
- Maven
- Fisiere de configurare YAML
- Docker
- GitHub Actions pentru CI/CD

## Structura Proiectului

```text
config/
data/
src/test/java/com/mihdur/tests/
.github/workflows/
```

## Configurare

Configuratia aplicatiei este stocata in fisierul:

```text
config/app.yaml
```

Fisierul contine informatii despre mediu, URL-ul aplicatiei si timeout-uri.

## Test API

Logica testului API este descrisa in fisierul:

```text
ApiTest.txt
```

Scenariul verifica:

- Executarea unui request GET
- Returnarea codului de raspuns 200
- Existenta campului `title` in raspuns

## Rularea Testelor Local

Pentru a rula testele local:

```bash
mvn test
```

## Construirea Imaginii Docker

Pentru construirea imaginii Docker:

```bash
docker build -t qa-final-project-java .
```

## Rularea Containerului Docker

Pentru pornirea containerului:

```bash
docker run qa-final-project-java
```

## Integrare Continua si Livrare Continua (CI/CD)

Pipeline-ul GitHub Actions executa automat urmatorii pasi la fiecare push pe ramura `main`:

1. Verifica codul sursa din repository.
2. Ruleaza testele Maven.
3. Construieste imaginea Docker.
4. Publica imaginea in Docker Hub.

## Tehnologii Utilizate

- Java 17
- Maven
- Docker
- GitHub Actions
- YAML
