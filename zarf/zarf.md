# Zarf Package Instructions

## Prerequisites

- Zarf CLI v0.67.0+
- Docker
- Java 21 / Maven

## Build the Application

```bash
./mvnw package
docker build -f src/main/docker/Dockerfile.jvm -t quarkus-zarf-app .
```

## Create Zarf Package

```bash
zarf package create --features "values=true" --confirm
```

## Deploy

Basic deployment:
```bash
zarf package deploy zarf-package-*.tar.zst --features "values=true" --confirm
```

Deploy with custom color:
```bash
zarf package deploy zarf-package-*.tar.zst --features "values=true" --values my-values.yaml --confirm
```

Example `my-values.yaml`:
```yaml
color: coral
```

## Configuration

| Value   | Default     | Description                          |
|---------|-------------|--------------------------------------|
| `color` | `steelblue` | Background color (CSS color name)    |
