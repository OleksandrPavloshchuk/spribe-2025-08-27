package tests.spribe.dto.unit;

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
    private Date dateFrom;
    private Date dateTo;
    private BigDecimal priceFrom;
    private BigDecimal priceTo;
    private Set<UnitType> unitTypes;
}
