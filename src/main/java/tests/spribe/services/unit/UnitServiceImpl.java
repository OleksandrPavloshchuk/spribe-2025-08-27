package tests.spribe.services.unit;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectUnitsRequest;
import tests.spribe.dto.unit.SelectUnitsResponse;
import tests.spribe.repositories.unit.UnitRepository;

@Service
@AllArgsConstructor
public class UnitServiceImpl implements UnitService {

    private final UnitRepository unitRepository;

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        return unitRepository.addUnit(addUnitRequest);
    }

    @Override
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        return unitRepository.selectUnits(selectUnitsRequest);
    }

}