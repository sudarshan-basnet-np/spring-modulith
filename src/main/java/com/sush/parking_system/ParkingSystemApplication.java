package com.sush.parking_system;

import com.sush.parking_system.allocation.Slot;
import com.sush.parking_system.allocation.SlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ParkingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParkingSystemApplication.class, args);
	}


	@Bean
	public CommandLineRunner initSlot(SlotRepository slotRepository) {
		return args -> {

			if(slotRepository.count() == 0){
				slotRepository.save(new Slot("A1", "11111"));
				slotRepository.save(new Slot("A2", "22222"));
				slotRepository.save(new Slot("A3", "33333"));
				slotRepository.save(new Slot("A4", "44444"));
				slotRepository.save(new Slot("A5", "555555"));
			}

		};
	}
}
