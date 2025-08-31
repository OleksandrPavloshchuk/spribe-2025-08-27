package tests.spribe.repositories.unit;

import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectFreeUnitsRequest;
import tests.spribe.dto.unit.SelectFreeUnitsResponse;

import java.math.BigDecimal;

public interface UnitRepository {
    AddUnitResponse addUnit(AddUnitRequest addUnitRequest);
    SelectFreeUnitsResponse selectFreeUnits(SelectFreeUnitsRequest selectFreeUnitsRequest);
    BigDecimal getUnitPrice(String name);
}
