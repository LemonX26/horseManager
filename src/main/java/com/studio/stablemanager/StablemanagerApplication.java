package com.studio.stablemanager;

import com.studio.stablemanager.model.Horse;
import com.studio.stablemanager.model.Stable;
import com.studio.stablemanager.model.StableManager;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StablemanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(StablemanagerApplication.class, args);
	}
	Horse h1 = new Horse("Rafał", 5, "Arabian",5000.0, 4.5);
	Horse h2 = new Horse("Burek", 4, "Thoroughbred",4500.0, 5);
	//Horse h2 = new Horse("Płotka", 8, "Mustang", HorseCondition.SICK,3000.0);

	@Bean
	public CommandLineRunner setupData(StableManager stableManager) {
		return args -> {
			Stable westernStable = new Stable("Western-Star", 5);
			h1.addRating(5);
			h1.addRating(6);
			h2.addRating(4);

			westernStable.addHorse(h1);
			westernStable.addHorse(h2);
            stableManager.addStable(westernStable.getStableName(), westernStable);

            // 4. Dodajemy drugą stadninę (pustą)
			Stable royalStable = new Stable("Royal-Stable", 10);
            stableManager.addStable(royalStable.getStableName(), royalStable);

            System.out.println(">>> System zainicjalizowany pomyślnie!");
			System.out.println(">>> UI dostępny pod: http://localhost:8080/ui");
			System.out.println(">>> API dostępne pod: http://localhost:8080/api/stable");
		};
	}


}
