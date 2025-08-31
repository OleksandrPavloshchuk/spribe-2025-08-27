package tests.spribe.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tests.spribe.dto.unit.AddUnitRequest;
import tests.spribe.dto.unit.AddUnitResponse;
import tests.spribe.dto.unit.SelectFreeUnitsRequest;
import tests.spribe.dto.unit.SelectFreeUnitsResponse;
import tests.spribe.services.unit.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/unit")
@Tag(name = "Units", description = "Add units and select them")
public class UnitController {

    private final UnitService unitService;

    @Operation(summary = "Create new unit.")
    @ApiResponse(responseCode = "201", description = "Unit is successfully created.")
    @PostMapping
    public ResponseEntity<AddUnitResponse> addUnit(@RequestBody AddUnitRequest addUnitRequest) {
        // Response code 201 CREATED is not used here, because getting unit by id is out of scope of this task,
        // so there is no URI for Location in this case.
        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .body(unitService.addUnit(addUnitRequest));
    }

    @Operation(summary = "Select units, available for booking by pages. Filter by price and start and end date.")
    @ApiResponse( responseCode = "200", description = "List of available units is retrieved.")
    @PostMapping("/selectFree")
    public ResponseEntity<SelectFreeUnitsResponse> selectFreeUnits(@RequestBody SelectFreeUnitsRequest selectFreeUnitsRequest) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .body(unitService.selectUnits(selectFreeUnitsRequest));
    }

}
