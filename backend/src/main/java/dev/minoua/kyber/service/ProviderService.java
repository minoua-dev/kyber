package dev.minoua.kyber.service;

import dev.minoua.kyber.domain.Provider;
import dev.minoua.kyber.dto.ProviderRequestDTO;
import dev.minoua.kyber.dto.ProviderResponseDTO;
import dev.minoua.kyber.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    public ProviderResponseDTO register(ProviderRequestDTO request){
        Provider provider = new Provider();
        provider.setId(UUID.randomUUID());
        provider.setName(request.getName());
        provider.setDescription(request.getDescription());
        provider.setAuthType(request.getAuthType());

        providerRepository.save(provider);

        return convertToResponseDTO(provider);
    }

    public List<ProviderResponseDTO> getAll(){
        return providerRepository.getAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private ProviderResponseDTO convertToResponseDTO(Provider provider) {
        return ProviderResponseDTO.builder().
                id(provider.getId())
                .name(provider.getName())
                .description(provider.getDescription())
                .authType(provider.getAuthType())
                .build();
    }
}
