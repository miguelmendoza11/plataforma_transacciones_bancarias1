package com.banco.ledger.contracts;

import java.util.Objects;

/** Validaciones Fail-Fast que usan los records. */
public final class Validaciones {

    private Validaciones() {
        throw new AssertionError("No instanciable");
    }

    public static String noVacio(String valor, String campo) {
        Objects.requireNonNull(valor, campo + " no puede ser nulo");
        if (valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede estar vacio");
        }
        return valor.strip();
    }
}
