package com.devicemanager.api.controllers;

import com.devicemanager.api.dtos.PostDeviceDto;
import com.devicemanager.api.dtos.PutDeviceDto;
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
    public ResponseEntity createDevice(@RequestBody PostDeviceDto dto)
    {
        if (dto.name.length() <= 1 || dto.requiredEnergy <= 0 || dto.ownerName.length() <= 1)
            return ResponseEntity.badRequest().build();

        boolean result = service.createDevice(dto.name, dto.requiredEnergy, dto.ownerName);

        if (!result)
            return ResponseEntity.badRequest().build();

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Device> updateDevice(@PathVariable Long id, @RequestBody PutDeviceDto dto)
    {
        if (dto.name.length() <= 1 || dto.requiredEnergy <= 0 || dto.ownerName.length() <= 1 || id < 0)
            return ResponseEntity.badRequest().build();

        Device device = service.updateDevice(id, dto.name, dto.requiredEnergy, dto.ownerName);

        if (device == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(device);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteDevice(@PathVariable Long id)
    {
        if (id < 0)
            return ResponseEntity.badRequest().build();

        boolean result = service.deleteDevice(id);

        if (!result)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }
}
