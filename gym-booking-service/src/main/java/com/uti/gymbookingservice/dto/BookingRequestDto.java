package com.uti.gymbookingservice.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record BookingRequestDto(
        @NotBlank(message = "El entrenador es obligatorio.")
        String trainerUsername,

        @NotBlank(message = "El nombre de la clase es obligatorio.")
        String className,

        @NotNull(message = "La fecha es obligatoria.")
        @Future(message = "La fecha debe ser futura.")
        LocalDateTime classDate
) {}