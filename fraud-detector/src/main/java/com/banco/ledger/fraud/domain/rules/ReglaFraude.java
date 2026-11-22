package com.banco.ledger.fraud.domain.rules;

import com.banco.ledger.contracts.TransactionEventRecord;

import java.util.Optional;

/** Patron Strategy: regla de fraude. Devuelve el motivo si se cumple. */
public interface ReglaFraude {
    Optional<String> evaluar(TransactionEventRecord evento);
}
