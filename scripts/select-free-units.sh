#!/bin/bash

set -x

JSON=$(printf '{"dateFrom":"%s","dateTo":"%s","priceFrom":%d,"priceTo":%d,"type":[]}' "$1" "$2" "$3" "$4")

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/unit/selectFree