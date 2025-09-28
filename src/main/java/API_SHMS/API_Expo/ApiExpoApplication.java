package API_SHMS.API_Expo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

@SpringBootApplication
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class ApiExpoApplication {

	public static void main(String[] args) {
		loadEnvironmentVariables();
		SpringApplication.run(ApiExpoApplication.class, args);
	}

	static void loadEnvironmentVariables() {
		// Verificar si estamos en Heroku (PORT es una variable que siempre existe en Heroku)
		boolean isHeroku = System.getenv("PORT") != null;

		if (isHeroku) {
			System.out.println("Ejecutando en Heroku - usando variables de entorno del sistema");
			String port = System.getenv("PORT");
			if (port == null) {
				port = "8080";
			}
			System.setProperty("server.port", port);
		}

		// Asegurar que el puerto de Heroku tenga prioridad
		String herokuPort = System.getenv("PORT");
		if (herokuPort != null) {
			System.setProperty("server.port", herokuPort);
		}
	}
}
