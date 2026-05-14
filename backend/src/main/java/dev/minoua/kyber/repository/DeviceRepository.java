package dev.minoua.kyber.repository;

import dev.minoua.kyber.domain.Device;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DeviceRepository {
    private static final List<Device> devices = new ArrayList<>();

    public Device save(Device device){
        devices.add(device);
        return device;
    }

    public List<Device> getAll(){
        return devices;
    }

    public Optional<Device> findById(UUID id){
        return devices.stream().filter(d -> d.getId().equals(id)).findFirst();
    }
}
