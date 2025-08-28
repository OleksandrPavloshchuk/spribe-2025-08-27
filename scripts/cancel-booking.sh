#!/bin/bash

set -x

URL=$(printf 'http://localhost:9080/booking/%d' "$1")

curl -v \
  -X DELETE \
  "$URL"
