package stage.ifm.analyticsservice.events;

import java.math.BigDecimal;
import java.util.Date;

public record OrderEvent(
        String orderId,
        Double totalAmount,
        Date date
) {}
