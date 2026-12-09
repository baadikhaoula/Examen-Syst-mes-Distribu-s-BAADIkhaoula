package stage.ifm.orderservice.kafka;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderEvent{
    (
        String orderId,
        Double totalAmount,
        Instant date
)
}