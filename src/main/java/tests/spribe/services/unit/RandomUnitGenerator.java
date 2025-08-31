package tests.spribe.services.unit;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tests.spribe.dto.unit.AddUnitRequest;

import java.math.BigDecimal;
import java.util.Random;
import java.util.UUID;
import java.util.random.RandomGenerator;

@Service
@RequiredArgsConstructor
public class RandomUnitGenerator {

    private final Random random = Random.from(RandomGenerator.getDefault());

    public AddUnitRequest generate() {
        final AddUnitRequest result = new AddUnitRequest();
        result.setName(UUID.randomUUID().toString());
        result.setDescription("random unit on init");
        result.setType(randomUnitType());
        result.setPrice(BigDecimal.valueOf(random.nextDouble(50.0, 250.0)));
        result.setFloor(random.nextInt(15) + 1);
        result.setRoomsCount(random.nextInt(5) + 1);
        return result;
    }

    private String randomUnitType() {
        // TODO in production migrate to enum and use custom JSON deserializer
        final String[] DEFAULT_TYPES = {"APARTMENTS", "HOME", "FLAT"};
        return DEFAULT_TYPES[random.nextInt(0, DEFAULT_TYPES.length)];
    }
}
