package tests.spribe.repositories.unit;

import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectUnitsRequest;
import tests.spribe.dto.unit.SelectUnitsResponse;

import java.math.BigDecimal;

public interface UnitRepository {
    AddUnitResponse addUnit(AddUnitRequest addUnitRequest);
    SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest);
    BigDecimal getUnitPrice(String name);
}
