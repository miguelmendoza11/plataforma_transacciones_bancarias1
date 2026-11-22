package com.banco.ledger.processor.application.port;

import com.banco.ledger.contracts.TransactionEventRecord;

/** Puerto para publicar el resultado en el ledger. */
public interface LedgerEventPublisher {
    void publicar(TransactionEventRecord evento);
}
