package com.ledz.gaikokugo.user.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponseDTO(
    UUID id,
    String email,
    String username,
    String firstName,
    String lastName,
    boolean isEmailVerified,
    Instant createdAt
) {
}
