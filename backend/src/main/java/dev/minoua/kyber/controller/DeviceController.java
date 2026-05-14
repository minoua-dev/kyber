package dev.minoua.kyber.controller;


import dev.minoua.kyber.domain.Device;
import dev.minoua.kyber.dto.DeviceRequestDTO;
import dev.minoua.kyber.dto.DeviceResponseDTO;
import dev.minoua.kyber.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public ResponseEntity<List<DeviceResponseDTO>> getAll(){
        return ResponseEntity.ok(deviceService.getAll());
    }

    @PostMapping
    public ResponseEntity<DeviceResponseDTO> register(@RequestBody @Valid DeviceRequestDTO device){
        DeviceResponseDTO registeredDevice = deviceService.createDevice(device);
        return new ResponseEntity<>(registeredDevice, HttpStatus.CREATED);

    }
}
