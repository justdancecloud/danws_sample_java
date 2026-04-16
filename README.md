# danws-sample-java

Minimal Java sample demonstrating the 4 server modes of
[`io.github.justdancecloud:dan-websocket`](https://central.sonatype.com/artifact/io.github.justdancecloud/dan-websocket)
pulled directly from Maven Central.

## Why

To give new users a copy-paste working project that spins up every mode
(`BROADCAST`, `PRINCIPAL`, `SESSION_TOPIC`, `SESSION_PRINCIPAL_TOPIC`)
without having to study the library sources first.

## What it does

Starts one server per mode on consecutive ports (default `19200`–`19203`),
performs a minimal mode-specific API call, and keeps them running.

## Requirements

- JDK 17+
- Maven 3.9+

## Run

```bash
mvn -q compile
mvn -q exec:java
```

Override the starting port:

```bash
mvn -q exec:java -Dexec.args="" -DbasePort=20000
```

Start-and-exit (smoke test):

```bash
mvn -q exec:java -DexitAfterStart=true
```

## Expected output

```
[start] BROADCAST                    ws://localhost:19200/
[ ok  ] BROADCAST                    running
[start] PRINCIPAL                    ws://localhost:19201/
[ ok  ] PRINCIPAL                    running
[start] SESSION_TOPIC                ws://localhost:19202/
[ ok  ] SESSION_TOPIC                running
[start] SESSION_PRINCIPAL_TOPIC      ws://localhost:19203/
[ ok  ] SESSION_PRINCIPAL_TOPIC      running

All 4 modes started. Press Ctrl+C to stop.
```

## Modes at a glance

| Mode | Shared state | Auth required | Topics |
|------|---|---|---|
| `BROADCAST` | 1 global | no | no |
| `PRINCIPAL` | per user | yes | no |
| `SESSION_TOPIC` | per session | no | yes |
| `SESSION_PRINCIPAL_TOPIC` | per session | yes | yes |

## License

MIT
