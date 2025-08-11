package com.example.rewardscratchcardmanagementsystem.configure;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class DatabaseConfigure {

    public static class SpringSecurityAuditorAware implements AuditorAware<String> {
        @Override
        public Optional<String> getCurrentAuditor() {
            // khi có Authen thì xác thực
            return Optional.of("system");
        }
    }
}
