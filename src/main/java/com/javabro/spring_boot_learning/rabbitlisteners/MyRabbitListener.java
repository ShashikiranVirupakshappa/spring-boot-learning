package com.javabro.spring_boot_learning.rabbitlisteners;

import com.javabro.spring_boot_learning.model.Employee;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class MyRabbitListener {

    RabbitTemplate rabbitTemplate;

    MyRabbitListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "sampleQueue")
    public void consume(String message) {
        if(message.isBlank()) {
            /*if message is blank then below code will directly publish the message to deadLetterExchange and deadLetterQueue without retry
            rabbitTemplate.convertAndSend("deadLetterExchange", "deadLetterRoutingKey", "input payload is empty");
            */

            /*in retry, we will throw an RuntimeException if the incoming message is blank and retry for specified number of times before publishing the message
            to deadLetterExchange and deadLetterQueue --- check application properties/application-test.yml file, there is retry configuration properties specified
             */
            System.out.println("message is blank");
            throw new RuntimeException("incoming message cannot be blank");
        }
        System.out.println("message posted to the sampleQueue is ===========> "+message);
    }

    @RabbitListener(queues = "employeeQueue")
    public void consume(Employee employee) {
        System.out.println("message posted to the employeeQueue is ===========> "+employee.getFirstName());
    }
}
