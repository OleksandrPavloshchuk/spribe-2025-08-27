package tests.spribe.services.unit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SelectUnitsResponse {
    private List<SelectUnitsResponseItem> units;
}
