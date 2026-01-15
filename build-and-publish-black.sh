#!/usr/bin/env bash

 ./mvnw clean package &&
 docker build -f src/main/docker/Dockerfile.jvm -t quarkus-zarf-app . &&
 pushd zarf &&
 ${LOCAL_ZARF_PATH}/zarf package create --features "values=true" --confirm &&
 ${LOCAL_ZARF_PATH}/zarf package deploy zarf-package-*.tar.zst --features "values=true" --set-values "color=black" --confirm ; popd
