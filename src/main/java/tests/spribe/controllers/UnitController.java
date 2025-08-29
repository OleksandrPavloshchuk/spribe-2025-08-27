package tests.spribe.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectUnitsRequest;
import tests.spribe.dto.unit.SelectUnitsResponse;
import tests.spribe.services.unit.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/unit")
public class UnitController {

    private final UnitService unitService;

    @PostMapping
    public ResponseEntity<AddUnitResponse> addUnit(@RequestBody AddUnitRequest addUnitRequest) {
        // Response code 201 CREATED is not used here, because getting unit by id is out of scope of this task,
        // so there is no URI for Location in this case.
        return ResponseEntity.ok(unitService.addUnit(addUnitRequest));
    }

    @PostMapping("/selectFree")
    public ResponseEntity<SelectUnitsResponse> selectFreeUnits(@RequestBody SelectUnitsRequest selectUnitsRequest) {
        return ResponseEntity.ok(unitService.selectUnits(selectUnitsRequest));
    }

}
