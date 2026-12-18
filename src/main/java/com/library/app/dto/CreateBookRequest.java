package com.library.app.dto;

import jakarta.validation.constraints.*;

public record CreateBookRequest(
        @NotBlank String title,
        @NotBlank String isbn,
        @NotNull @Min(1450) @Max(2100) Integer publishedYear,
        @NotNull @Min(1) Integer copies,
        @NotNull Long authorId
) {}