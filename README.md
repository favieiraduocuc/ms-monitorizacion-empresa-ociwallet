# ms-monitorizacion (empresa) - Local y OCI (Wallet)

Este microservicio **consume** los tópicos Kafka:
- `ubicaciones_vehiculos`
- `horarios`

y **persiste** en Oracle usando JPA.

## Perfiles
- `local` (default): Oracle XE local `XEPDB1`
- `oci`: Oracle Autonomous Database usando Wallet

### Ejecutar LOCAL
```bash
mvn spring-boot:run
```

Variables típicas:
- `DB_URL=jdbc:oracle:thin:@localhost:1521/XEPDB1`
- `DB_USER=system`
- `DB_PASSWORD=oracle`

### Ejecutar OCI (Wallet)
1) El wallet viene en la carpeta `wallet/` del proyecto.
2) Ejecuta con profile `oci`:

```bash
SPRING_PROFILES_ACTIVE=oci \
DB_USER=ADMIN \
DB_PASSWORD=TU_PASSWORD \
mvn spring-boot:run
```

Por defecto usa el servicio `e3b36pp7kcyu525d_high`.
Si quieres otro:
- `e3b36pp7kcyu525d_medium`
- `e3b36pp7kcyu525d_low`
- `e3b36pp7kcyu525d_tp`
- `e3b36pp7kcyu525d_tpurgent`

Cambia `DB_URL`, por ejemplo:
```bash
DB_URL="jdbc:oracle:thin:@e3b36pp7kcyu525d_tp?TNS_ADMIN=/app/wallet"
```

### Probar endpoints
- `GET /api/health`
- `GET /api/ubicaciones`
- `GET /api/horarios`

## Nota
En Docker, el `Dockerfile` copia `wallet/` a `/app/wallet`.
Si prefieres, puedes montar el wallet como volumen en docker-compose.
