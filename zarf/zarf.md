# Zarf Package Instructions

## Prerequisites

- Zarf CLI v0.67.0+
- Docker
- Java 21 / Maven
- UDS Core (for ingress via `*.uds.dev`)

## Build the Application

```bash
./mvnw package
docker build -f src/main/docker/Dockerfile.jvm -t quarkus-zarf-app .
```

## Create Zarf Package

```bash
cd zarf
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

## Access the App

After deployment to a UDS Core cluster, the app is available at:

```
https://quarkus-zarf-app.uds.dev
```

## Configuration

| Value   | Default     | Description                          |
|---------|-------------|--------------------------------------|
| `color` | `steelblue` | Background color (CSS color name)    |

## What Gets Deployed

- `Namespace` - quarkus-zarf-app
- `Deployment` - app container with APP_COLOR env var
- `Service` - ClusterIP on port 8080
- `UDS Package` - exposes app via tenant gateway at quarkus-zarf-app.uds.dev
