package id.co.xl.rbt;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SpringBootWebApplication.class)
				.properties("spring.config.name:"+SpringBootWebApplication.SPRING_CONFIG_NAME);
	}

}
