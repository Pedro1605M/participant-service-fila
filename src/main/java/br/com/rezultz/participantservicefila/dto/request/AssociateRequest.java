package br.com.rezultz.participantservicefila.dto.request;

public record AssociateRequest(
        String name,
        String document,
        String email,
        String mobile,
        String phone
) {}