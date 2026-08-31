package br.com.rezultz.participantservicefila.dto.request;

public record AddressRequest(
        String street,
        String number,
        String city,
        String state
) {}