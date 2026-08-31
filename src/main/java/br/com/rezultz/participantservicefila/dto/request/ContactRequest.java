package br.com.rezultz.participantservicefila.dto.request;

public record ContactRequest (
        String name,
        String email,
        String mobile,
        String phone
){}
