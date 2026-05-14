package dev.minoua.kyber.repository;

import dev.minoua.kyber.domain.Provider;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ProviderRepository {
    private static final List<Provider> providers = new ArrayList<>();

    public Provider save(Provider provider){
        providers.add(provider);
        return provider;
    }

    public List<Provider> getAll(){
        return providers;
    }

    public Optional<Provider> findById(UUID id){
        return providers.stream().filter(d -> d.getId().equals(id)).findFirst();
    }
}
