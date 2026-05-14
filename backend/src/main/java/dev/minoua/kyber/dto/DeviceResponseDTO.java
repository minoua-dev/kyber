package dev.minoua.kyber.dto;


import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DeviceResponseDTO {
    private UUID id;
    private String name;
    private String macAddress;
    private String category;
    private String status;
    private String providerName;
}
