#!/bin/bash

set -x

JSON=$(printf '{"unitId":%d,"userName":"%s","start":"%s", "end":"%s"}' "$1" "$2" "$3" "$4")

curl -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/booking