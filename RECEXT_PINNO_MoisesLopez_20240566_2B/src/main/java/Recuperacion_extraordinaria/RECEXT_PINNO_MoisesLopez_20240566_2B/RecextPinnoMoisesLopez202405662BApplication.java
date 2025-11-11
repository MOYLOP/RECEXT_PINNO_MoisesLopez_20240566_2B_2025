package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RecextPinnoMoisesLopez202405662BApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entities().forEch(entry->
				System.setProperty(entry.getKey(), entry.getValue())
		);
		SpringApplication.run(RecextPinnoMoisesLopez202405662BApplication.class, args);
	}

}
