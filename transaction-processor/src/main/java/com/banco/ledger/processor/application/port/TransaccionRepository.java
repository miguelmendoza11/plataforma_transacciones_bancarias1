package com.banco.ledger.processor.application.port;

import com.banco.ledger.contracts.TxId;
import com.banco.ledger.processor.domain.model.Transaccion;

/** Puerto para guardar transacciones. */
public interface TransaccionRepository {

    void guardar(Transaccion tx);

    /** Para la idempotencia: RabbitMQ puede reentregar el mismo comando. */
    boolean existe(TxId id);
}
