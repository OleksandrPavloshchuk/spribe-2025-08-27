package tests.spribe.repositories.unit;

import tests.spribe.services.unit.AddUnitRequest;
import tests.spribe.services.unit.AddUnitResponse;
import tests.spribe.services.unit.SelectUnitsRequest;
import tests.spribe.services.unit.SelectUnitsResponse;

public interface UnitRepository {
    AddUnitResponse addUnit(AddUnitRequest addUnitRequest);
    SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest);
}
