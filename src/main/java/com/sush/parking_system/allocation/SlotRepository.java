package com.sush.parking_system.allocation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {

  Optional<Slot> findFirstByAvailableTrue();

  @Query("select s from Slot s where s.vehicleNumber = :vehicleNumber and s.available = :available")
  Optional<Slot> findByVehicleNumberAndAvailableFalse(String vehicleNumber, boolean available);
}
