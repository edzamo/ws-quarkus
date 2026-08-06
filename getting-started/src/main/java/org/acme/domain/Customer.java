package org.acme.domain;

public record Customer(
    int id,
    String name,
    String address,
    String email,
    String phoneNumber
) {

}
