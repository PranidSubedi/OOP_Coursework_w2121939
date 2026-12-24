package uk.ac.westminster.it_support_desk.services.SLA_VariantRule;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Primary
public class VariantSLA implements SLARule{
    @Override
    public LocalDateTime calculateDeadline(String priority) {
        return switch (priority) {
            case "CRITICAL" -> LocalDateTime.now().plusHours(2);
            case "HIGH" -> LocalDateTime.now().plusHours(4);
            case "MEDIUM" -> LocalDateTime.now().plusHours(12);
            case "LOW" -> LocalDateTime.now().plusHours(24);
            default -> LocalDateTime.now().plusDays(2);
        };
    }
}
