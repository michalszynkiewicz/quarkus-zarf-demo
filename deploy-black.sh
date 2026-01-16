#!/usr/bin/env bash

 ${LOCAL_ZARF_PATH}/zarf package deploy zarf-package-*.tar.zst --features "values=true" --set-values "color=black" --confirm ; popd
