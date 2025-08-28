package tests.spribe.services.booking;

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
    private Long id;
    private String unitName;
    private String userName;
    private Date started;
    private Date ended;
    private Date added;
}
