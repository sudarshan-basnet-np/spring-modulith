package com.sush.parking_system.allocation;

import jakarta.persistence.*;

@Entity
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "slot_code")
    private String slotCode;

    @Column(name = "available")
    private boolean available;

    @Column(name = "vehicle_number")
    private String vehicleNumber;

    public Slot() {

    }

    public Slot(String slotCode, String vehicleNumber) {
        this.slotCode = slotCode;
        this.vehicleNumber = vehicleNumber;
        this.available = true;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSlotCode() {
        return slotCode;
    }

    public void setSlotCode(String slotCode) {
        this.slotCode = slotCode;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
