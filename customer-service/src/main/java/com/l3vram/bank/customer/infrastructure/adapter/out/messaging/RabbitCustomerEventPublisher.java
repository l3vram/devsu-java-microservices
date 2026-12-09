package com.l3vram.bank.customer.infrastructure.adapter.out.messaging;

import com.l3vram.bank.customer.domain.event.CustomerEvent;
import com.l3vram.bank.customer.domain.port.out.CustomerEventPublisherPort;
import com.l3vram.bank.customer.infrastructure.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RabbitCustomerEventPublisher implements CustomerEventPublisherPort {

    private static final Logger log = LoggerFactory.getLogger(RabbitCustomerEventPublisher.class);

    private final ApplicationEventPublisher applicationEventPublisher;
    private final RabbitTemplate rabbitTemplate;

    public RabbitCustomerEventPublisher(ApplicationEventPublisher applicationEventPublisher,
                                        RabbitTemplate rabbitTemplate) {
        this.applicationEventPublisher = applicationEventPublisher;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publish(CustomerEvent event) {
        applicationEventPublisher.publishEvent(event);
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void sendAfterCommit(CustomerEvent event) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.CUSTOMER_EXCHANGE, event.type().routingKey(), event);
            log.info("Evento {} publicado para cliente {}", event.type(), event.customerId());
        } catch (AmqpException ex) {
            log.error("No se pudo publicar el evento {} del cliente {}", event.eventId(), event.customerId(), ex);
        }
    }
}
