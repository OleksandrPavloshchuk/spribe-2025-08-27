package tests.spribe.dto.unit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SelectFreeUnitsResponse {
    @Schema(description = "page with part of list of units")
    private List<SelectFreeUnitsResponseItem> units;
    @Schema(description = "total number of list of units")
    private Integer totalCount;
}
