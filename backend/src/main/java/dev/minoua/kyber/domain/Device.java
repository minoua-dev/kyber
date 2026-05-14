package dev.minoua.kyber.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Device {
    private UUID id;
    private String name;
    private String model;
    private String macAddress;
    private String category;
    private String status;


    private Provider provider;
}
