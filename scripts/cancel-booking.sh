#!/bin/bash

URL=$(printf 'http://localhost:9080/booking/%d' "$1")

curl -X DELETE \
  "$URL"
