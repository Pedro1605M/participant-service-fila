package br.com.rezultz.participantservicefila.service;

import br.com.rezultz.participantservicefila.dto.request.ParticipantProducerRequest;
import br.com.rezultz.participantservicefila.dto.response.ParticipantProducerResponse;
import br.com.rezultz.participantservicefila.producer.ParticipantProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParticipantService {
    private final ParticipantProducer participantProducer;

    public ParticipantProducerResponse createParticipant(ParticipantProducerRequest request){
        ParticipantProducerResponse response = new ParticipantProducerResponse(request);
        return participantProducer.createParticipant(response);
    }
}
