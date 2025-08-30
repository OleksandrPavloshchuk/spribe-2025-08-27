package tests.spribe.dto.booking;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/**
 * This class has the same structure as the AddBookingResponse, but its purpose differs.
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GetBookingResponse {
    @Schema(description = "ID of booking")
    private Long id;
    @Schema(description = "name of unit (key field)")
    private String unitName;
    @Schema(description = "name of user, who creates a unit (key field)")
    private String userName;
    @Schema(description = "book unit from this date")
    private Date started;
    @Schema(description = "book unit until this date")
    private Date ended;
    @Schema(description = "timestamp of booking creation")
    private Date added;
}
