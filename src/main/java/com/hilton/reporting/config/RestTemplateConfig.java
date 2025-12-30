package com.hilton.reporting.config;

import java.util.Collections;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import com.hilton.reporting.util.CorrelationIdInterceptor;
import lombok.RequiredArgsConstructor;

/**
 * @author 2814408
 */
@Configuration
@RequiredArgsConstructor
public class RestTemplateConfig {

    private final CorrelationIdInterceptor correlationIdInterceptor;

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setInterceptors(
            Collections.singletonList(correlationIdInterceptor)
        );
        return restTemplate;
    }
}
