package br.com.rezultz.participantservicefila.dto.request;

public record ParticipantProducerRequest(
            String document,
            String name,
            ContactRequest contact,
            AddressRequest address,
            AssociateRequest associate
    ) {}

