package dev.minoua.kyber.controller;


import dev.minoua.kyber.dto.ProviderRequestDTO;
import dev.minoua.kyber.dto.ProviderResponseDTO;
import dev.minoua.kyber.service.ProviderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    @GetMapping
    public ResponseEntity<List<ProviderResponseDTO>> listAll(){
        return ResponseEntity.ok(providerService.getAll());
    }

    @PostMapping
    public ResponseEntity<ProviderResponseDTO> register(@RequestBody @Valid ProviderRequestDTO provider){
        ProviderResponseDTO registeredProvider = providerService.register(provider);
        return new ResponseEntity<>(registeredProvider, HttpStatus.CREATED);
    }
}
