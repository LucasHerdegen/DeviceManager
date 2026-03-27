package com.devicemanager.api.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Devices")
@Getter
@Setter
public class Device
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private int requiredEnergy;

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
