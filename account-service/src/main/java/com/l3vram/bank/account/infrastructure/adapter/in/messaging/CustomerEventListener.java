package com.l3vram.bank.account.infrastructure.adapter.in.messaging;

import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.port.in.SyncCustomerUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventListener {

    private static final Logger log = LoggerFactory.getLogger(CustomerEventListener.class);

    private final SyncCustomerUseCase syncCustomerUseCase;

    public CustomerEventListener(SyncCustomerUseCase syncCustomerUseCase) {
        this.syncCustomerUseCase = syncCustomerUseCase;
    }

    @RabbitListener(queues = "${app.messaging.customer-queue}")
    public void onCustomerEvent(CustomerEventMessage event) {
        log.info("Customer event received: type={}, customerId={}, eventId={}",
                event.type(), event.customerId(), event.eventId());
        syncCustomerUseCase.sync(new CustomerReference(
                event.customerId(), event.name(), event.active(), event.occurredAt()));
    }
}
