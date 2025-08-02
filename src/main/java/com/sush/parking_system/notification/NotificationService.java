package com.sush.parking_system.notification;

import com.sush.parking_system.event.VehicleEnteredEvent;
import com.sush.parking_system.event.VehicleExitedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @EventListener
    public void notifyOnVehicleEntry(VehicleEnteredEvent vehicleEnteredEvent) {
        logger.info("Notifying on vehicle entry: vehicle number = {}, entry time = {}", vehicleEnteredEvent.vehicleNumber(), vehicleEnteredEvent.entryTime());
    }


    @EventListener
    public void notifyOnVehicleExit(VehicleExitedEvent vehicleExitedEvent) {
        logger.info("Notifying on vehicle exit: vehicle number = {}, exit time = {}",
                vehicleExitedEvent.vehicleNumber(),
                vehicleExitedEvent.exitTime());
    }
}
