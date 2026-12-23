package uk.ac.westminster.it_support_desk.services.SLA_VariantRule;

import java.time.LocalDateTime;

public interface SLARule{
    LocalDateTime calculateDeadline (String priority);
}
