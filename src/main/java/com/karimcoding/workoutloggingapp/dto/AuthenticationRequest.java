package com.karimcoding.workoutloggingapp.dto;

public record AuthenticationRequest(
        String email,
        String password
) {
}
