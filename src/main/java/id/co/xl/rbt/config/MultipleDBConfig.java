package id.co.xl.rbt.config;
import javax.sql.DataSource;

import org.springframework.boot.autoconfigure.jdbc.DataSourceBuilder;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class MultipleDBConfig {
			
	@Bean(name = "dsCrbt")
	@Primary
	@ConfigurationProperties(prefix = "spring.datasource")
	public DataSource crbtDataSource() {
		return DataSourceBuilder.create().build();
	}

	@Bean(name = "crbtJdbcTemplate")
	public JdbcTemplate crbtjdbcTemplate(DataSource dsCrbt) {
		return new JdbcTemplate(dsCrbt);
	}
	
	@Bean(name = "dsRbtuser")
	@ConfigurationProperties(prefix = "spring.ds_rbtuser")
	public DataSource rbtuserDataSource() {
		return  DataSourceBuilder.create().build();
	}

	@Bean(name = "rbtuserJdbcTemplate")
	public JdbcTemplate rbtuserJdbcTemplate(DataSource dsRbtuser) {
		return new JdbcTemplate(dsRbtuser);
	}	
	
}