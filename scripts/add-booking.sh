#!/bin/bash

set -x

JSON=$(printf '{"userName": "%s", "unitName":"%s", "started":"%s", "ended":"%s"}' "$1" "$2" "$3" "$4")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/booking