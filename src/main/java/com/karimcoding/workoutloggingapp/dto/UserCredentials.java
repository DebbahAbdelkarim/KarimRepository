package com.karimcoding.workoutloggingapp.dto;

import java.time.LocalDate;

public record UserCredentials(
        String name,
        String lastName,
        String email,
        LocalDate dateOfBirth
        )
{
}
