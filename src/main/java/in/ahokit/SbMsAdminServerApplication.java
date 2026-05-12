package in.ahokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@SpringBootApplication
@EnableAdminServer
public class SbMsAdminServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbMsAdminServerApplication.class, args);
	}

}
