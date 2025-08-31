package tests.spribe.services.unit;

import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectFreeUnitsRequest;
import tests.spribe.dto.unit.SelectFreeUnitsResponse;

public interface UnitService {
    AddUnitResponse addUnit(AddUnitRequest addUnitRequest);
    SelectFreeUnitsResponse selectUnits(SelectFreeUnitsRequest selectFreeUnitsRequest);
}
