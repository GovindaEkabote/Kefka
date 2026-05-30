package com.consumer.consumer;


import com.consumer.dto.EmployeeDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class KefkaConsumer {

    public static final String EMPLOYEE_TOPIC = "employee_topic";

    private final ObjectMapper objectMapper;

    public KefkaConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = EMPLOYEE_TOPIC)
    public void consume(String message) {
        EmployeeDto employeeDto = null;
        try{
            employeeDto = objectMapper.readValue(message, EmployeeDto.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("------------------------------------");
        System.out.println("EmployeeDto: " + employeeDto.getId());
        System.out.println("EmployeeDto: " + employeeDto.getName());
        System.out.println("EmployeeDto: " + employeeDto.getEmail());
        System.out.println("EmployeeDto: " + employeeDto.getCompany());
        System.out.println("EmployeeDto: " + employeeDto.getAddress().getCity());
        System.out.println("------------------------------------");

    }
}
