package com.sush.parking_system.allocation;

import com.sush.parking_system.event.VehicleEnteredEvent;
import com.sush.parking_system.event.VehicleExitedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class SlotApplicationService {

    private static final Logger logger = LoggerFactory.getLogger(SlotApplicationService.class);

    private final SlotRepository slotRepository;

    public SlotApplicationService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @EventListener
    public void vehicleEntry(VehicleEnteredEvent event) {
        Slot slot = slotRepository.findFirstByAvailableTrue().orElseThrow( () ->  new RuntimeException("No available slot"));
        slot.setAvailable(false);
        slot.setVehicleNumber(event.vehicleNumber());
        Slot slotDB = slotRepository.save(slot);

        logger.info("Allocated slot {} to vehicle {}", slotDB.getSlotCode(), event.vehicleNumber() );
    }

    @EventListener
    public void vehicleExit(VehicleExitedEvent event) {
        Slot slot = slotRepository.findByVehicleNumberAndAvailableFalse(event.vehicleNumber(), false)
                .orElseThrow(() -> new RuntimeException("Invalid vehicle number"));
        slot.setAvailable(true);
        slot.setVehicleNumber(null);
        Slot slotDB = slotRepository.save(slot);

        logger.info("Removing slot {} to vehicle {}", slotDB.getSlotCode(), event.vehicleNumber() );
    }

    //Trying to fetch from another service
    public Slot getNextAvailableSlot() {
        return slotRepository.findFirstByAvailableTrue().orElseThrow( () ->  new RuntimeException("No available slot"));
    }
}
