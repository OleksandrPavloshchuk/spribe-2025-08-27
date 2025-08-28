#!/bin/bash

set -x

JSON=$(printf '{"name":"%s", "description":"%s", "floor":%d, "roomCount":%d, "type":"%s", "price":%f}' "$1" "$2" "$3" "$4" "$5" "$6")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/unit