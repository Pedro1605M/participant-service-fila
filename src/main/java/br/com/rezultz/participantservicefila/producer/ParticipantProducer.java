package br.com.rezultz.participantservicefila.producer;

import br.com.rezultz.participantservicefila.config.RabbitMQConfig;
import br.com.rezultz.participantservicefila.dto.response.ParticipantProducerResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ParticipantProducer {
    private final RabbitTemplate rabbitTemplate;

    public ParticipantProducerResponse createParticipant(ParticipantProducerResponse response){
        log.info("Participant do documento: {} enviado para a fila ", response.request().document());
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                response
        );
        return response;
    }
}
