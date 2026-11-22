package com.banco.ledger.contracts;

/** Nombres de las colas y topics, en un solo lugar. */
public final class Topologia {

    private Topologia() {
        throw new AssertionError("No instanciable");
    }

    // RabbitMQ
    public static final String COLA_TRANSFER_COMMANDS = "transfer_commands";
    /** Cola donde quedan los comandos que fallaron 3 veces (DLQ). */
    public static final String COLA_TRANSFER_COMMANDS_DLQ = "transfer_commands.dlq";
    public static final String COLA_EMAIL = "email_queue";

    // Kafka
    public static final String TOPIC_TRANSACTIONS_LOG = "transactions_log";
    public static final String TOPIC_FRAUD_ALERTS = "fraud_alerts";
}
