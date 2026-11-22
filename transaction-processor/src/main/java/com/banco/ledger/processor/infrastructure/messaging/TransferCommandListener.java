package com.banco.ledger.processor.infrastructure.messaging;

import com.banco.ledger.contracts.Topologia;
import com.banco.ledger.contracts.TransferCommandRecord;
import com.banco.ledger.processor.application.ProcesarTransferenciaService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

/** Lee transfer_commands y llama al caso de uso. */
@Component
public class TransferCommandListener {

    private final ProcesarTransferenciaService procesarTransferencia;

    public TransferCommandListener(ProcesarTransferenciaService procesarTransferencia) {
        this.procesarTransferencia = Objects.requireNonNull(procesarTransferencia);
    }

    @RabbitListener(queues = Topologia.COLA_TRANSFER_COMMANDS)
    public void onMessage(TransferCommandRecord comando) {
        procesarTransferencia.procesar(comando);
    }
}
