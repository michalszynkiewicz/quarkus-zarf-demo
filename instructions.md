```bash
uds deploy k3d-core-demo:0.58.1
```

```bash
zarf package create --features "values=true" --confirm
```

```bash
/home/michal/work/zarf/zarf package deploy zarf-package-*.tar.zst --features "values=true" --set-values "color=black" --confirm
```

