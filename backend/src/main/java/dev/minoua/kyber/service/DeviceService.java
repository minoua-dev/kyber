package dev.minoua.kyber.service;

import dev.minoua.kyber.domain.Device;
import dev.minoua.kyber.domain.Provider;
import dev.minoua.kyber.dto.DeviceRequestDTO;
import dev.minoua.kyber.dto.DeviceResponseDTO;
import dev.minoua.kyber.repository.DeviceRepository;
import dev.minoua.kyber.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;
    private final ProviderRepository providerRepository;

    public DeviceService(DeviceRepository deviceRepository, ProviderRepository providerRepository) {
        this.deviceRepository = deviceRepository;
        this.providerRepository = providerRepository;
    }

    public DeviceResponseDTO createDevice(DeviceRequestDTO request){
        Provider provider = providerRepository.findById(request.getProviderId()).orElseThrow(() -> new RuntimeException("Provider not found"));

        Device device = new Device();
        device.setId(UUID.randomUUID());
        device.setName(request.getName());
        device.setModel(request.getModel());
        device.setMacAddress(request.getMacAddress());
        device.setCategory(request.getCategory());
        device.setStatus("OFF");
        device.setProvider(provider);

        deviceRepository.save(device);

        return convertToResponseDTO(device);
    }

    public List<DeviceResponseDTO> getAll() {
        return deviceRepository.getAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private DeviceResponseDTO convertToResponseDTO(Device device) {
        return DeviceResponseDTO.builder()
                .id(device.getId())
                .name(device.getName())
                .macAddress(device.getMacAddress())
                .category(device.getCategory())
                .status(device.getStatus())
                .providerName(device.getProvider().getName())
                .build();
    }
}
