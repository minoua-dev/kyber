package dev.minoua.kyber.dto;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data
@Builder
public class ProviderResponseDTO {
    private UUID id;
    private String name;
    private String description;
    private String authType;
}