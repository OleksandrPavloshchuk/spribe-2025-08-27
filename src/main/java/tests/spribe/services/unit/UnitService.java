package tests.spribe.services.unit;

import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectUnitsRequest;
import tests.spribe.dto.unit.SelectUnitsResponse;

public interface UnitService {
    AddUnitResponse addUnit(AddUnitRequest addUnitRequest);
    SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest);
}
