package tests.spribe.services.unit;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectFreeUnitsRequest;
import tests.spribe.dto.unit.SelectFreeUnitsResponse;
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
    public SelectFreeUnitsResponse selectUnits(SelectFreeUnitsRequest selectFreeUnitsRequest) {
        return unitRepository.selectFreeUnits(selectFreeUnitsRequest);
    }

}