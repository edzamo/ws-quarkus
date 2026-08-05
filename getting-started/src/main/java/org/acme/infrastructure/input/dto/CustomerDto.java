package org.acme.infrastructure.input.dto;

public record CustomerDto(
    String name,
    String address,
    String email,
    String phoneNumber
) {

}
