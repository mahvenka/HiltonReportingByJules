package com.hilton.reporting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication(scanBasePackages = {"com.hilton.reporting", "com.hilton.reporting.config"})
@EnableScheduling
@EnableJpaRepositories(basePackages = "com.hilton.reporting.repository")
@EnableJpaAuditing
@EntityScan(basePackages = "com.hilton.reporting.domain")
@EnableTransactionManagement
public class HiltonReportingApplication {

	public static void main(String[] args) {
		SpringApplication.run(HiltonReportingApplication.class, args);
	}

}
