package com.l3vram.bank.account.infrastructure.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Value("${app.messaging.customer-exchange}")
    private String exchange;

    @Value("${app.messaging.customer-queue}")
    private String queue;

    @Bean
    TopicExchange customerExchange() {
        return new TopicExchange(exchange, true, false);
    }

    @Bean
    DirectExchange customerDeadLetterExchange() {
        return new DirectExchange(exchange + ".dlx", true, false);
    }

    @Bean
    Queue customerQueue() {
        return QueueBuilder.durable(queue)
                .deadLetterExchange(exchange + ".dlx")
                .deadLetterRoutingKey(queue + ".dlq")
                .build();
    }

    @Bean
    Queue customerDeadLetterQueue() {
        return QueueBuilder.durable(queue + ".dlq").build();
    }

    @Bean
    Binding customerBinding() {
        return BindingBuilder.bind(customerQueue()).to(customerExchange()).with("customer.*");
    }

    @Bean
    Binding customerDeadLetterBinding() {
        return BindingBuilder.bind(customerDeadLetterQueue()).to(customerDeadLetterExchange()).with(queue + ".dlq");
    }

    @Bean
    MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        converter.setAlwaysConvertToInferredType(true);
        return converter;
    }
}
