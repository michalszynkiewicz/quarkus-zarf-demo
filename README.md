# Zarf and Quarkus

## Running the quarkus app
```bash
./mvnw clean quarkus:dev 
```

## Building the zarf package
```bash
cd zarf
zarf package create --features "values=true" --confirm
```

## Deploying the zarf package
```bash
zarf package deploy zarf-package-*.tar.zst --features "values=true" --confirm
```
