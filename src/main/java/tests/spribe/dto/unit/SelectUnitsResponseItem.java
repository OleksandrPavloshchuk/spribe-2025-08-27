package tests.spribe.dto.unit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tests.spribe.services.unit.UnitType;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SelectUnitsResponseItem {
    private String name;
    private String description;
    private int floor;
    private int roomsCount;
    private UnitType type;
    private BigDecimal price;
}
