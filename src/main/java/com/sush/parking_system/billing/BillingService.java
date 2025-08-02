package com.sush.parking_system.billing;

import com.sush.parking_system.event.VehicleExitedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class BillingService {


    private final BillingRepository billingRepository;

    public BillingService(BillingRepository billingRepository) {
        this.billingRepository = billingRepository;
    }

    @EventListener
    public void handleVehicleExit(VehicleExitedEvent event) {
        Duration duration = Duration.between(event.entryTime(), event.exitTime());
        long minutes = duration.toMinutes();

        BigDecimal hours = BigDecimal.valueOf(minutes)
                .divide(BigDecimal.valueOf(60), 0, RoundingMode.CEILING);

        BigDecimal ratePerHour = BigDecimal.valueOf(50);

        BigDecimal parkingFee = hours.multiply(ratePerHour);

        BillingRecord billingRecord = new BillingRecord();
        billingRecord.setBillingTime(LocalDateTime.now());
        billingRecord.setAmount(parkingFee);
        billingRecord.setVehicleNumber(event.vehicleNumber());
        billingRepository.save(billingRecord);


    }

}
