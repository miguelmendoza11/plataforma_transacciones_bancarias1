package com.banco.ledger.api.infrastructure.messaging;

import com.banco.ledger.api.application.port.TransferCommandPublisher;
import com.banco.ledger.contracts.Topologia;
import com.banco.ledger.contracts.TransferCommandRecord;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Objects;

/** Publica el comando en RabbitMQ. */
@Component
public class RabbitTransferCommandPublisher implements TransferCommandPublisher {

    private final RabbitTemplate rabbitTemplate;

    public RabbitTransferCommandPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = Objects.requireNonNull(rabbitTemplate);
    }

    @Override
    public void publicar(TransferCommandRecord comando) {
        Objects.requireNonNull(comando, "comando no puede ser nulo");
        rabbitTemplate.convertAndSend(Topologia.COLA_TRANSFER_COMMANDS, comando);
    }
}
