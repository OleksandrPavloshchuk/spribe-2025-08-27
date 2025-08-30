package tests.spribe.dto.payment;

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
    private Long id;
    private String userName;
    private Date paymentDate;
    private BigDecimal amount;
}
