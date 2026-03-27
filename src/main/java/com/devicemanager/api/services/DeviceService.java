package com.devicemanager.api.services;

import com.devicemanager.api.entities.Device;
import com.devicemanager.api.repositories.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeviceService
{
    private final DeviceRepository repository;

    public List<Device> getDevice()
    {
        return repository.findAll();
    }

    public Device getDevice(Long id)
    {
        try
        {
            Device device = repository.findById(id).orElse(null);
            return device;
        }
        catch (Exception ignored) { }

        return null;
    }

    public boolean createDevice(String name, int requiredEnergy, String ownerName)
    {
        Device newDevice = new Device(name, requiredEnergy, ownerName);
        repository.save(newDevice);

        return true;
    }

    public Device updateDevice(Long id, String name, int requiredEnergy, String ownerName)
    {
        try
        {
            Device device = repository.findById(id).orElse(null);

            device.setName(name);
            device.setRequiredEnergy(requiredEnergy);
            device.setOwnerName(ownerName);

            repository.save(device);

            return device;
        }
        catch (Exception ignored) { }

        return null;
    }

    public boolean deleteDevice(Long id)
    {
        try
        {
            repository.deleteById(id);

            return true;
        } catch (Exception ignored) {}

        return false;
    }
}
