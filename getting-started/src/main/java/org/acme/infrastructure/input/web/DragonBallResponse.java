package org.acme.infrastructure.input.web;

public record DragonBallResponse(
    int id,
    String name,
    String ki,
    String maxKi,
    String race,
    String gender,
    String description
    //String image
 //   String affiliation,
 //   String deletedAt
) {

}
