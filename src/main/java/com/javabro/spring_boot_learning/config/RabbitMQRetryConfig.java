package com.javabro.spring_boot_learning.config;

import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.rabbit.retry.RejectAndDontRequeueRecoverer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.interceptor.RetryOperationsInterceptor;

@Configuration
public class RabbitMQRetryConfig {

    @Bean
    public RetryOperationsInterceptor sampleQueueRetryOperationsInterceptor() {
        return RetryInterceptorBuilder.stateless()
                .backOffOptions(1000, 1, 10000)
                .maxAttempts(3)
                .recoverer(new RejectAndDontRequeueRecoverer())
                .build();
    }

    @Bean
    public RetryOperationsInterceptor employeeQueueRetryOperationsInterceptor() {
        return RetryInterceptorBuilder.stateless()
                .backOffOptions(1000, 1, 10000)
                .maxAttempts(5)
                .recoverer(new RejectAndDontRequeueRecoverer())
                .build();
    }
}
