package tests.spribe.dto.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddPaymentRequest {
    @Schema(description = "name of user (key field)")
    private String userName;
    @Schema(description = "ID of booking (key field)")
    private Long bookingId;
}
