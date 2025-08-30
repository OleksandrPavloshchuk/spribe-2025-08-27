package tests.spribe.dto.unit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tests.spribe.services.unit.UnitType;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SelectUnitsRequest {
    @Schema(description = "start of period")
    private Date dateFrom;
    @Schema(description = "end of period")
    private Date dateTo;
    @Schema(description = "low limit of price")
    private BigDecimal priceFrom;
    @Schema(description = "high limit of price")
    private BigDecimal priceTo;
    @Schema(description = "unit types (empty - select all types)")
    private Set<UnitType> unitTypes;
    @Schema(description = "offset of page in records")
    private Integer offset;
    @Schema(description = "page limit in records")
    private Integer limit;
}
