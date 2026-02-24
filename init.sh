#!/usr/bin/env bash
set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
INIT_DIR="$SCRIPT_DIR/.init"
IDENTITY_CONFIG_DIR="$INIT_DIR/uds-identity-config"

uds deploy k3d-core-demo:0.61.1

# Clone uds-identity-config if not already present
if [ ! -d "$IDENTITY_CONFIG_DIR" ]; then
    echo "Cloning uds-identity-config..."
    mkdir -p "$INIT_DIR"
    git clone --depth 1 --branch main https://github.com/defenseunicorns/uds-identity-config.git "$IDENTITY_CONFIG_DIR"
else
    echo "uds-identity-config already cloned, skipping..."
fi

# Run integration setup
cd "$IDENTITY_CONFIG_DIR"
uds run uds-core-integration-setup
