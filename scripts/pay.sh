#!/bin/bash

set -x

JSON=$(printf '{"userName": "%s", "bookingId": "%d"}' "$1" "$2" )

curl -v \
  -X POST \
  -H "Content-Type: application/json" \
  -d "$JSON" \
  http://localhost:9080/payment