package tests.spribe.services.booking;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddBookingResponse {
    private Long id;
    private String unitName;
    private String userName;
    private Date started;
    private Date ended;
    private Date added;
}
