package org.acme.domain;

public record DragonBallCharacter(
    int id,
    String name,
    String ki,
    String maxKi,
    String race,
    String gender,
    String description,
    String image,
    String affiliation,
    String deletedAt
) {
    
}
