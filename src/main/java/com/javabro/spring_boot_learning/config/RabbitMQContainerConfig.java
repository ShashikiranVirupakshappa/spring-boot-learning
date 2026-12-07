package com.javabro.spring_boot_learning.config;

import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.interceptor.RetryOperationsInterceptor;

@Configuration
public class RabbitMQContainerConfig {

    @Bean
    public SimpleRabbitListenerContainerFactory sampleQueueListenerContainerFactory(ConnectionFactory connectionFactory, RetryOperationsInterceptor sampleQueueRetryOperationsInterceptor, MessageConverter messageConverter) {
        SimpleRabbitListenerContainerFactory simpleRabbitListenerContainerFactory = new SimpleRabbitListenerContainerFactory();
        simpleRabbitListenerContainerFactory.setConnectionFactory(connectionFactory);
        simpleRabbitListenerContainerFactory.setAdviceChain(sampleQueueRetryOperationsInterceptor);
        simpleRabbitListenerContainerFactory.setMessageConverter(messageConverter);
        return simpleRabbitListenerContainerFactory;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory employeeQueueListenerContainerFactory(ConnectionFactory connectionFactory, RetryOperationsInterceptor employeeQueueRetryOperationsInterceptor, MessageConverter messageConverter) {
        SimpleRabbitListenerContainerFactory simpleRabbitListenerContainerFactory = new SimpleRabbitListenerContainerFactory();
        simpleRabbitListenerContainerFactory.setConnectionFactory(connectionFactory);
        simpleRabbitListenerContainerFactory.setAdviceChain(employeeQueueRetryOperationsInterceptor);
        simpleRabbitListenerContainerFactory.setMessageConverter(messageConverter);
        return simpleRabbitListenerContainerFactory;
    }
}
