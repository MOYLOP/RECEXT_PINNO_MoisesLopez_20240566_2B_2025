package Recuperacion_extraordinaria.RECEXT_PINNO_MoisesLopez_20240566_2B;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(RecextPinnoMoisesLopez202405662BApplication.class);
	}

}
