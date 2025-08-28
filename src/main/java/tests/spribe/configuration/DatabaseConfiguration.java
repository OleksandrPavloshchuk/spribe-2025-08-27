package tests.spribe.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * There are some mistakes, when these parameters are located in application.yaml
 */

@Configuration
public class DatabaseConfiguration {

    @Bean
    public DataSource dataSource() {
        final HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/booking");
        config.setUsername("testuser");
        config.setPassword("testpass");
        config.setDriverClassName("org.postgresql.Driver");
        return new HikariDataSource(config);
    }
}
