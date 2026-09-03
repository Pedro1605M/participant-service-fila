package br.com.rezultz.participantservicefila.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class RabbitMQConfig {
    //public static final String EXCHANGE = "participant.exchange";
    public static final String EXCHANGE = "participant.parterns.exchange";
    //public static final String ROUTING_KEY = "participant.service.fila.routingKey";
    public static final String ROUTING_KEY = "participant.service.partners.routingKey";

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public MessageConverter messageConverter(){
        return new JacksonJsonMessageConverter();
    }


}
