package com.banco.ledger.email.application.port;

import com.banco.ledger.contracts.EmailCommandRecord;

/** Puerto para enviar un correo. */
public interface EmailSender {
    void enviar(EmailCommandRecord comando);
}
