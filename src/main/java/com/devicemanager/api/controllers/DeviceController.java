package com.devicemanager.api.controllers;

import com.devicemanager.api.entities.Device;
import com.devicemanager.api.services.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/device")
@RequiredArgsConstructor
public class DeviceController
{
    private final DeviceService service;

    @GetMapping
    public ResponseEntity<List<Device>> getDevices()
    {
        List<Device> devices = service.getDevice();
        return ResponseEntity.ok(devices);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDevice(@PathVariable Long id)
    {
        Device device = service.getDevice(id);

        if (device == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(device);
    }

    @PostMapping
    public ResponseEntity createDevice(String name, int requiredEnergy, String ownerName)
    {
        if (name.length() <= 1 || requiredEnergy <= 0 || ownerName.length() <= 1)
            return ResponseEntity.badRequest().build();

        boolean result = service.createDevice(name, requiredEnergy, ownerName);

        if (!result)
            return ResponseEntity.badRequest().build();

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Device> updateDevice(@PathVariable Long id,String name, int requiredEnergy, String ownerName)
    {
        if (name.length() <= 1 || requiredEnergy <= 0 || ownerName.length() <= 1 || id < 0)
            return ResponseEntity.badRequest().build();

        Device device = service.updateDevice(id, name, requiredEnergy, ownerName);

        if (device == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(device);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteDevice(Long id)
    {
        if (id < 0)
            return ResponseEntity.badRequest().build();

        boolean result = service.deleteDevice(id);

        if (!result)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }
}
