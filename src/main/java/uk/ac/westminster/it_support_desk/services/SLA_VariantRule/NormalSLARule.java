package uk.ac.westminster.it_support_desk.services.SLA_VariantRule;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class NormalSLARule implements SLARule{
    @Override
    public LocalDateTime calculateDeadline(String priority) {
        return LocalDateTime.now().plusDays(2);
    }
}
