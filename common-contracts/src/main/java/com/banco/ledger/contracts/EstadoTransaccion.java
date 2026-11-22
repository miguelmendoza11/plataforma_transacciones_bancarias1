package com.banco.ledger.contracts;

/** Nombre del estado que viaja en los eventos. El patron State esta en el processor. */
public enum EstadoTransaccion {
    RECIBIDA,
    PROCESANDO,
    COMPLETED,
    REJECTED,
    SOSPECHOSA
}
