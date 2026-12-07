package com.javabro.spring_boot_learning.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public MessageConverter getMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate getRabbitMQTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        System.out.println("creating rabbitmqtemplate for asynchronous communication");
        System.out.println("conectionFactory: "+connectionFactory.getClass().getName());
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter);
        return rabbitTemplate;
    }

    @Bean
    public DirectExchange testExchange() {
        return new DirectExchange("testExchange");
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange("deadLetterExchange");
    }
    @Bean
    public Queue sampleQueue() {
        return QueueBuilder.durable("sampleQueue")
                .quorum()
                .withArgument("x-dead-letter-exchange", "deadLetterExchange")
                .withArgument("x-dead-letter-routing-key", "deadLetterRoutingKey")
                .build();
    }

    @Bean
    public Queue employeeQueue() {
        return QueueBuilder.durable("employeeQueue")
                .quorum()
                .withArgument("x-dead-letter-exchange", "deadLetterExchange")
                .withArgument("x-dead-letter-routing-key", "deadLetterEmployeeRoutingKey")
                .build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable("deadLetterQueue").quorum().build();
    }

    @Bean
    public Queue deadLetterEmployeeQueue() {
        return QueueBuilder.durable("deadLetterEmployeeQueue").quorum().build();
    }

    @Bean
    public Binding deadLetterEmployeeQueueToExchangeBinding() {
        return BindingBuilder.bind(deadLetterEmployeeQueue())
                .to(deadLetterExchange())
                .with("deadLetterEmployeeRoutingKey");
    }

    @Bean
    public Binding deadLetterQueueToExchangeBinding() {
        return BindingBuilder.bind(deadLetterQueue())
                .to(deadLetterExchange())
                .with("deadLetterRoutingKey");
    }

    @Bean
    public Binding sampleQueueToExchangeBinding() {
        return BindingBuilder.bind(sampleQueue())
                .to(testExchange())
                .with("sq");
    }

    @Bean
    public Binding employeeQueueToExchangeBinding() {
        return BindingBuilder.bind(employeeQueue())
                .to(testExchange())
                .with("eq");
    }
}
