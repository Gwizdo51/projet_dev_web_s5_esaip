package fr.gwizdo.springBootDemo.demo.dto.response;

import java.time.Instant;

public record UserResponseDto(
        String name,
        String email,
        String imageUrl,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {}
