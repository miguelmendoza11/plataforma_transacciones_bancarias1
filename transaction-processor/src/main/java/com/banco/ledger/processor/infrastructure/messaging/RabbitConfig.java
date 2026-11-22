package com.banco.ledger.processor.infrastructure.messaging;

import com.banco.ledger.contracts.Topologia;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Cola transfer_commands con su DLQ (los que fallan 3 veces van a la DLQ). */
@Configuration
public class RabbitConfig {

    @Bean
    Queue transferCommandsQueue() {
        return QueueBuilder.durable(Topologia.COLA_TRANSFER_COMMANDS)
                .deadLetterExchange("")
                .deadLetterRoutingKey(Topologia.COLA_TRANSFER_COMMANDS_DLQ)
                .build();
    }

    @Bean
    Queue transferCommandsDeadLetterQueue() {
        return QueueBuilder.durable(Topologia.COLA_TRANSFER_COMMANDS_DLQ).build();
    }

    @Bean
    MessageConverter jsonMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }
}
