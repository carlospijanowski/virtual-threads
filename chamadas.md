 
```bash
URL="http://localhost:8080/estudo/thread-basica"
TOTAL=50
i=1

while [ $i -le $TOTAL ]; do
echo "[$i/$TOTAL] Chamando $URL"

curl -s -o /dev/null -w "HTTP %{http_code} | tempo=%{time_total}s\n" "$URL"

i=$((i + 1))
done
```

```bash
#!/bin/bash

URL="http://localhost:8080/estudo/thread-bloqueante"
TOTAL=50
i=1

while [ $i -le $TOTAL ]; do
  echo "[$i/$TOTAL] Disparando $URL"

  curl -s -o /dev/null -w "Request $i | HTTP %{http_code} | tempo=%{time_total}s\n" "$URL" &

  i=$((i + 1))
done

wait

echo "Todas as requests terminaram."
```