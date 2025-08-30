package tests.spribe.dto.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExportPaymentRequest {
    @Schema(description = "ID of payment (key field)")
    private Long id;
    @Schema(description = "name of user (key field)")
    private String userName;
    @Schema(description = "timestamp of payment")
    private Date paymentDate;
    @Schema(description = "amount of payment")
    private BigDecimal amount;
}
