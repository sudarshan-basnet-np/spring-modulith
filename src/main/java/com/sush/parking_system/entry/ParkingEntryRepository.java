package com.sush.parking_system.entry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ParkingEntryRepository extends JpaRepository<ParkingEntry, Long> {


    @Query("select p from ParkingEntry p where p.vehicleNumber = :vehicleNumber and  p.active = :active")
    Optional<ParkingEntry> findByVehicleNumberAndActiveTrue(String vehicleNumber, boolean active);
}
