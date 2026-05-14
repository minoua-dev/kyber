package dev.minoua.kyber.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProviderRequestDTO {
    @NotBlank(message = "Select the name of the provider of your device.")
    private String name;

    private String description;

    @NotBlank(message = "The authentication type is mandatory. (API_KEY, OAUTH2, etc)")
    private String authType;
}