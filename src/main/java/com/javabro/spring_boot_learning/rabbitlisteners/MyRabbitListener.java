package com.javabro.spring_boot_learning.rabbitlisteners;

import com.javabro.spring_boot_learning.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MyRabbitListener {

    RabbitTemplate rabbitTemplate;

    MyRabbitListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "sampleQueue", containerFactory = "sampleQueueListenerContainerFactory")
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

    @RabbitListener(queues = "employeeQueue", containerFactory = "employeeQueueListenerContainerFactory")
    public void consume(Employee employee) {
        if(employee == null) {
            log.debug("employee object is null");
            throw new RuntimeException("employee object is null");
        }
        if(employee.getSalary() == null || employee.getSalary() < 0) {
            log.debug("employee salary is null or salary is negative");
            //rabbitTemplate.convertAndSend("deadLetterExchange", "deadLetterEmployeeRoutingKey", "employee salary is negative");
            throw new RuntimeException("employee object is null");
        }else if(employee.getDepartment() == null || (employee.getDepartment().getDepartmentCode() == null || employee.getDepartment().getDepartmentCode().isBlank())) {
            log.debug("employee department is null or employee department code is null or missing");
            //rabbitTemplate.convertAndSend("deadLetterExchange", "deadLetterEmployeeRoutingKey", "employee is not assigned to department");
            throw new RuntimeException("employee object is null");
        }

        log.debug("message posted to the employeeQueue is ===========> {}", employee.getFirstName());
    }
}
