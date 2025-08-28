package tests.spribe.services.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UnitsInitializer implements CommandLineRunner {

    private final UnitService unitService;
    private final RandomUnitGenerator randomUnitGenerator;

    @Override
    public void run(String... args) throws Exception {
        for( int i = 0; i < 10; i++) {
            unitService.addUnit(randomUnitGenerator.generate());
        }
    }
}
