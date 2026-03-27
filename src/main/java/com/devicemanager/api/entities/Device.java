package com.devicemanager.api.entities;

import jakarta.persistence.*;
import lombok.Setter;

@Entity
@Table(name = "Devices")
public class Device
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String name;

    @Setter
    @Column
    private int requiredEnergy;

    @Setter
    @Column(nullable = false)
    private String ownerName;

    public Device() {}

    public Device(String name, int requiredEnergy, String ownerName)
    {
        this.name = name;
        this.requiredEnergy = requiredEnergy;
        this.ownerName = ownerName;
    }
}
