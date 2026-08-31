package br.com.rezultz.participantservicefila.controller;

import br.com.rezultz.participantservicefila.dto.request.ParticipantProducerRequest;
import br.com.rezultz.participantservicefila.dto.response.ParticipantProducerResponse;
import br.com.rezultz.participantservicefila.service.ParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/participant/producer")
@RequiredArgsConstructor
public class ParticipantProducerController {

    private final ParticipantService participantService;

    @PostMapping
    public ResponseEntity<ParticipantProducerResponse> createParticipant(@RequestBody ParticipantProducerRequest request){
        ParticipantProducerResponse response = participantService.createParticipant(request);
        return ResponseEntity.accepted().body(response);
    }
}
