package com.banco.ledger.dashboard.domain;

import com.banco.ledger.contracts.EstadoTransaccion;
import com.banco.ledger.contracts.MontoDinero;
import com.banco.ledger.contracts.TransactionEventRecord;
import com.banco.ledger.contracts.TxId;
import com.banco.ledger.contracts.Validaciones;

import java.util.Objects;

/** Fila del dashboard (modelo de lectura). */
public record TransaccionVista(
        TxId txId,
        String fromUser,
        String toUser,
        MontoDinero amount,
        EstadoTransaccion status,
        boolean sospechosa,
        String motivoFraude,
        String motivoRechazo) {

    public TransaccionVista {
        Objects.requireNonNull(txId, "tx_id es obligatorio");
        fromUser = Validaciones.noVacio(fromUser, "from_user");
        toUser = Validaciones.noVacio(toUser, "to_user");
        Objects.requireNonNull(amount, "amount es obligatorio");
        Objects.requireNonNull(status, "status es obligatorio");
        if (sospechosa) {
            motivoFraude = Validaciones.noVacio(motivoFraude, "motivo_fraude");
        } else if (motivoFraude != null) {
            throw new IllegalArgumentException("Una transaccion no sospechosa no lleva motivo de fraude");
        }
        if (status != EstadoTransaccion.REJECTED && motivoRechazo != null) {
            throw new IllegalArgumentException("Solo una transaccion rechazada lleva motivo de rechazo");
        }
    }

    // el motivo de rechazo viene en el campo "reason" del evento
    public static TransaccionVista desde(TransactionEventRecord evento) {
        Objects.requireNonNull(evento, "evento no puede ser nulo");
        String motivoRechazo = evento.status() == EstadoTransaccion.REJECTED ? evento.reason() : null;
        return new TransaccionVista(evento.txId(), evento.fromUser(), evento.toUser(),
                evento.amount(), evento.status(), false, null, motivoRechazo);
    }

    public TransaccionVista marcarSospechosa(String motivo) {
        return new TransaccionVista(txId, fromUser, toUser, amount, EstadoTransaccion.SOSPECHOSA, true, motivo, null);
    }
}
