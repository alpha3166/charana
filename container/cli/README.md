# Usage

## With Podman/Docker

To build image:

    podman build -f Containerfile -t charana-cli ../..

To run:

    podman run -it --rm charana-cli 漢字

## With Podman/Docker Compose

To run:

    podman compose run --rm cli 漢字
