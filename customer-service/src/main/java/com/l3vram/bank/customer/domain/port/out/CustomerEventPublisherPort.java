package com.l3vram.bank.customer.domain.port.out;

import com.l3vram.bank.customer.domain.event.CustomerEvent;

public interface CustomerEventPublisherPort {

    void publish(CustomerEvent event);
}
