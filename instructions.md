# Presentation instructions

## Preparing the proper Zarf binary
The project uses unreleased Zarf features. 
To build and deploy the package, check out the branch from https://github.com/zarf-dev/zarf/pull/4466 and build it locally
Then, set LOCAL_ZARF_PATH env variable to the directory of the Zarf project.

## Initializing the cluster
Most of the feature would work on a clean zarfed kubernetes cluster, but we add some extras:
* UDS route/URI for the service
* Auth service

To initialize a UDS flavor of a zarfed cluster run: