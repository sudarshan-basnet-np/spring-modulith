package com.sush.parking_system;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class ParkingSystemApplicationTests {

	@Test
	void contextLoads() {

		ApplicationModules modules = ApplicationModules.of(ParkingSystemApplication.class).verify();

		new Documenter(modules)
//				.writeModulesAsPlantUml()
//				.writeIndividualModulesAsPlantUml()
				.writeDocumentation();
	}

}
