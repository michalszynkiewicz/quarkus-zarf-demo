#!/usr/bin/env bash

pushd zarf && zarf package deploy zarf-package-*.tar.zst --features "values=true" --set-values "color=black" --confirm; popd
