package tests.spribe.dto.booking;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddBookingRequest {
    @Schema(description = "name of unit (key field)")
    private String unitName;
    @Schema(description = "name of user, who creates a unit (key field)")
    private String userName;
    @Schema(description = "book unit from this date")
    private Date started;
    @Schema(description = "book unit until this date")
    private Date ended;
}
