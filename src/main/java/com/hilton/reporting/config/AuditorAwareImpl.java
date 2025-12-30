package com.hilton.reporting.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        // For now, we'll just return a static user. In a real application, this would be the current logged-in user.
        return Optional.of("SYSTEM");
    }
}
