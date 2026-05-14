package dev.minoua.kyber.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.UUID;

@Data
public class DeviceRequestDTO {

    @NotBlank(message="To register a device, choose a name first.")
    private String name;

    private String model;

    @NotBlank(message = "Insert the MAC address of the device.")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$", message = "MAC address format invalid")
    private String macAddress;

    @NotBlank(message="Your device needs to be in a category.")
    private String category;

    @NotNull(message="Select a provider")
    private UUID providerId;
}
