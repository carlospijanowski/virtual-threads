#!/bin/bash

URL="http://localhost:8080/estudo/thread-basica"
TOTAL=50
i=1

while [ $i -le $TOTAL ]; do
  echo "[$i/$TOTAL] Chamando $URL"

  curl -s -o /dev/null -w "HTTP %{http_code} | tempo=%{time_total}s\n" "$URL"

  i=$((i + 1))
done

#!/bin/bash
URL="http://localhost:8080/estudo/thread-bloqueante"
TOTAL=3
i=1

while [ $i -le $TOTAL ]; do
  echo "[$i/$TOTAL] Chamando $URL"

  curl -s -o /dev/null -w "HTTP %{http_code} | tempo=%{time_total}s\n" "$URL"

  i=$((i + 1))
done