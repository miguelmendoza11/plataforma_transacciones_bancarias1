package com.banco.ledger.api.web;

import com.banco.ledger.contracts.Divisa;
import com.banco.ledger.contracts.MontoDinero;
import com.banco.ledger.contracts.TransferCommandRecord;
import com.banco.ledger.contracts.TxId;
import com.banco.ledger.contracts.Validaciones;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/** Datos que llegan en el POST /transfer. currency es opcional (COP). */
public record TransferRequest(
        @JsonProperty("from_user") String fromUser,
        @JsonProperty("to_user") String toUser,
        @JsonProperty("amount") BigDecimal amount,
        @JsonProperty("currency") Divisa currency) {

    @JsonCreator
    public TransferRequest {
        fromUser = Validaciones.noVacio(fromUser, "from_user");
        toUser = Validaciones.noVacio(toUser, "to_user");
        Objects.requireNonNull(amount, "amount es obligatorio");
        MontoDinero.de(amount); // Fail-Fast: un monto <= 0 se rechaza aqui, en la entrada
        currency = Objects.requireNonNullElse(currency, Divisa.porDefecto());
    }

    public TransferRequest(String fromUser, String toUser, BigDecimal amount) {
        this(fromUser, toUser, amount, null);
    }

    // la misma cuenta la rechaza TransferCommandRecord
    public TransferCommandRecord toComando(TxId txId, Instant solicitadaEn) {
        return new TransferCommandRecord(txId, fromUser, toUser, MontoDinero.de(amount), solicitadaEn);
    }
}
