package com.sush.parking_system.entry;

import com.sush.parking_system.event.VehicleExitedEvent;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExitService {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final ParkingEntryRepository parkingEntryRepository;

    public ExitService(ApplicationEventPublisher applicationEventPublisher,
                       ParkingEntryRepository parkingEntryRepository) {
        this.applicationEventPublisher = applicationEventPublisher;
        this.parkingEntryRepository = parkingEntryRepository;
    }

    public void vehicleExit(String vehicleNumber) {

        if(StringUtils.isBlank(vehicleNumber)){
            return;
        }

        ParkingEntry parkingEntry = parkingEntryRepository.findByVehicleNumberAndActiveTrue(vehicleNumber, true).orElseThrow(() -> new RuntimeException("No active parking entry"));

        parkingEntry.setExitTime(LocalDateTime.now());
        parkingEntry.setActive(false);
        ParkingEntry parkingEntryDB = parkingEntryRepository.save(parkingEntry);


        applicationEventPublisher.publishEvent(new VehicleExitedEvent(vehicleNumber, parkingEntryDB.getEntryTime(), parkingEntryDB.getExitTime()));

    }
}
