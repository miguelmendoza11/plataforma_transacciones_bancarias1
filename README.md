# Plataforma de Transacciones Bancarias (Ledger de Eventos)

Núcleo de un sistema bancario P2P con **CQRS / Event Sourcing**:
RabbitMQ como *Command Bus*, Kafka como *Event Bus* (ledger inmutable) y PostgreSQL para auditoría.

Proyecto para **Programación Orientada a Objetos**, **Sistemas Operativos** y **Sistemas Distribuidos**.
Equipo: Miguel, Juanse, Andrés. Reparto en [`docs/REPARTO.md`](docs/REPARTO.md).

## Arquitectura

```
POST /transfer
     │
 transaction-api ──(RabbitMQ: transfer_commands)──► transaction-processor ──► PostgreSQL
                                                          │
                                         (Kafka: transactions_log, key = tx_id)
                         ┌────────────────────────┼─────────────────────────┐
                         ▼                        ▼                         ▼
                  fraud-detector         dashboard-aggregator       notification-router
                   │        │              ▲        │ WebSocket :8081       │
            PostgreSQL  (Kafka: fraud_alerts)┘      ▼                       │
                                             dashboard.html    (RabbitMQ: email_queue)
                                                                 ▲          │
                                                     ad-generator┘          ▼
                                                               email-worker ×3 réplicas
```

## Estructura del repositorio

| Módulo | Rol | Responsable | Estado |
|---|---|---|---|
| `common-contracts` | Records inmutables compartidos (`TransferCommandRecord`, `TransactionEventRecord`, `FraudAlertRecord`, `EmailCommandRecord`, `MontoDinero`, `TxId`) y divisas admitidas (`Divisa`, solo COP) | Todos | ✅ Hecho |
| `transaction-processor` | Rabbit → dominio rico (State/Strategy) → PostgreSQL → Kafka | **Miguel** | ✅ Hecho |
| `fraud-detector` | Kafka stateful + Strategy → PostgreSQL → Kafka | **Miguel** | ✅ Hecho |
| `transaction-api` | REST → RabbitMQ | Juanse | ✅ Hecho |
| `dashboard-aggregator` | Kafka (2 topics) → vista materializada → WebSocket | Juanse | ✅ Hecho |
| `notification-router` | Kafka → Strategy de directorio → RabbitMQ (solo `COMPLETED`) | Andrés | ✅ Hecho |
| `ad-generator` | `@Scheduled` + catálogo round-robin → RabbitMQ | Andrés | ✅ Hecho |
| `email-worker` | RabbitMQ consumer ×3 réplicas, *fair dispatch* (servicio de **referencia**) | Andrés | ✅ Hecho |

Cada servicio sigue arquitectura hexagonal:

```
com.banco.ledger.<servicio>
├── domain/            entidades ricas, State, Strategy (Java puro, sin Spring)
├── application/       casos de uso (@Service) + port/ (interfaces de salida)
└── infrastructure/    adaptadores: Rabbit, Kafka, JPA, WebSocket
```

> **Patrón a copiar:** `email-worker` muestra el flujo completo
> *listener → caso de uso → puerto → adaptador* y su prueba con Mockito.

## Cómo ejecutar

Requisitos: JDK 17+, Maven 3.9+, Docker con Compose v2.

```bash
mvn test
```

```bash
docker compose up --build
```

```bash
curl -X POST localhost:8080/transfer -H 'Content-Type: application/json' -d '{"from_user":"A","to_user":"B","amount":50}'
```

`currency` es opcional: si no viene se asume `COP`; cualquier otra divisa responde `400`.
Las cuentas de la demo son A, B, C, D y E con $1.000.000,00.

Para lanzar los dos flujos del enunciado ($50 y $20.000) de una vez (en Windows, con Git Bash):

```bash
bash scripts/demo.sh
```

- Dashboard: http://localhost:8081/dashboard.html (la de $20.000 sale en rojo como `SOSPECHOSA`)
- Consola RabbitMQ: http://localhost:15672 (guest / guest)
- Saldos de las cuentas: http://localhost:8082/cuentas (el dashboard los muestra arriba de las transacciones)
- Ver el reparto entre réplicas: `docker compose logs -f email-worker`
- Evidencias de Sistemas Operativos: [`docs/EVIDENCIAS-SO.md`](docs/EVIDENCIAS-SO.md)

## Convenciones

- JSON en `snake_case` (`tx_id`, `from_user`…), definido en los records de `common-contracts`.
- Nombres de colas/topics en `Topologia` — nunca strings sueltos.
- Inyección **solo por constructor**; nada de `@Autowired` en campos.
- Sin setters en el dominio; las entidades JPA viven separadas en `infrastructure/persistence`.
- Pruebas de dominio sin Spring (AAA); pruebas de servicio con `@ExtendWith(MockitoExtension.class)`.
