#!/usr/bin/env bash

 ./mvnw clean package &&
 docker build -f src/main/docker/Dockerfile.jvm -t quarkus-zarf-app . &&
 pushd zarf &&
 zarf package create --features "values=true" --confirm &&
 /home/michal/work/zarf/zarf package deploy zarf-package-*.tar.zst --features "values=true" --confirm ; popd