package id.co.xl.rbt;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching (proxyTargetClass=true)
public class SpringBootWebApplication {
	public static final String SPRING_CONFIG_NAME="mobileweb";

	public static void main(String[] args) throws Exception {
		//SpringApplication.run(SpringBootWebApplication.class, args);
		new SpringApplicationBuilder(SpringBootWebApplication.class)
			.properties("spring.config.name:"+SPRING_CONFIG_NAME)
			.application()
			.run(args);
	}

}