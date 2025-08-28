package tests.spribe.services.unit;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UnitServiceImpl implements UnitService {

    @Override
    public AddUnitResponse addUnit(AddUnitRequest addUnitRequest) {
        // TODO
        return new AddUnitResponse();
    }

    @Override
    public SelectUnitsResponse selectUnits(SelectUnitsRequest selectUnitsRequest) {
        // TODO
        return new SelectUnitsResponse();
    }
}
