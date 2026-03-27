package com.devicemanager.api.repositories;

import com.devicemanager.api.entities.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long>
{

}
