package com.library.app.dto;

import com.library.app.model.*;
import com.library.app.repository.*;
import jakarta.validation.constraints.NotBlank;


public record CreateAuthorRequest(
        @NotBlank String name,
        String country
) {}
