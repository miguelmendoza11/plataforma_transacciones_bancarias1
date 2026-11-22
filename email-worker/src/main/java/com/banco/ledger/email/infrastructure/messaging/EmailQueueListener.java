package com.banco.ledger.email.infrastructure.messaging;

import com.banco.ledger.contracts.EmailCommandRecord;
import com.banco.ledger.contracts.Topologia;
import com.banco.ledger.email.application.DespacharEmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

/** Lee email_queue. Las replicas se reparten los mensajes. */
@Component
public class EmailQueueListener {

    private final DespacharEmailService despacharEmail;

    public EmailQueueListener(DespacharEmailService despacharEmail) {
        this.despacharEmail = Objects.requireNonNull(despacharEmail);
    }

    @RabbitListener(queues = Topologia.COLA_EMAIL)
    public void onMessage(EmailCommandRecord comando) {
        despacharEmail.despachar(comando);
    }
}
