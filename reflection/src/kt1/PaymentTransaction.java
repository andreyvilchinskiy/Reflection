package kt1;

import java.math.BigDecimal;
import java.time.LocalDateTime;
//информации о транзакции
public record PaymentTransaction(
        String id,
        BigDecimal amount,
        PaymentStatus status,
        LocalDateTime createdAt
) {
    @Override
    public String toString() {
        return "PaymentTransaction{" +
                "id='" + id + '\'' +
                ", amount=" + amount + " RUB" +
                ", status=" + status.name().toLowerCase() +
                ", createdAt=" + createdAt +
                '}';
    }
}