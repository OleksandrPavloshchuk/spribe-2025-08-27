package tests.spribe;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class CheckDataSource implements CommandLineRunner {

    private final DataSource dataSource;

    public CheckDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) {
        System.out.println(">>> DataSource is: " + dataSource);
    }
}
