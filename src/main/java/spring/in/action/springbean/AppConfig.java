package spring.in.action.springbean;

import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class AppConfig {

    @ConfigurationProperties( "spring.datasource.mysql")
    @Bean
    public DataSourceProperties dataSourceProperties(){
        return new DataSourceProperties();
    }
    @Bean
    public DataSource dataSource(){
        return dataSourceProperties().initializeDataSourceBuilder().build();
    }
}
