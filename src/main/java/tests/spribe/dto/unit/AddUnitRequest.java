package tests.spribe.dto.unit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddUnitRequest {
    @Schema(description = "name of unit (key field)")
    private String name;
    @Schema(description = "information about of unit")
    private String description;
    @Schema(description = "floor of unit")
    private int floor;
    @Schema(description = "count of rooms in unit")
    private int roomsCount;
    // TODO use dedicated enum with custom deserializer here ("" -> null)
    @Schema(description = "type of unit")
    private String type;
    @Schema(description = "daily price of unit")
    private BigDecimal price;
}
