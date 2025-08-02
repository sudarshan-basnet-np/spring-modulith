package com.sush.parking_system.entry;


import com.sush.parking_system.allocation.SlotApplicationService;
import com.sush.parking_system.event.VehicleEnteredEvent;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EntryService {

    private final ParkingEntryRepository parkingEntryRepository;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final SlotApplicationService slotApplicationService;

//    @Autowired
//    private  SlotApplicationService slotApplicationService;

    public EntryService(ParkingEntryRepository parkingEntryRepository,
                        ApplicationEventPublisher applicationEventPublisher,
                        SlotApplicationService slotApplicationService) {
        this.parkingEntryRepository = parkingEntryRepository;
        this.applicationEventPublisher = applicationEventPublisher;
        this.slotApplicationService = slotApplicationService;
    }

    /*
    * TODO save vehicle entry details to DB
    * TODO allocate a parking slot // This must written on allocation module
    *  TODO notification to the user
    * */


    public void vehicleEntry(String vehicleNumber) {

        if(StringUtils.isBlank(vehicleNumber)){
            return;
        }

        if(slotApplicationService.getNextAvailableSlot() == null) {
            throw new RuntimeException("No available slot!!!");
        }

        ParkingEntry parkingEntry = new ParkingEntry();
        parkingEntry.setVehicleNumber(vehicleNumber);
        parkingEntry.setEntryTime(LocalDateTime.now());
        parkingEntry.setActive(true);
        ParkingEntry parkingEntryDB = parkingEntryRepository.save(parkingEntry);

        //publish an event using a kafka

        applicationEventPublisher.publishEvent(new VehicleEnteredEvent(vehicleNumber, parkingEntryDB.getEntryTime()));

    }
}
