package org.acme.domain;

public record Customer(
    String id,
    String name,
    String address,
    String email,
    String phoneNumber
) {

}
