package com.spring.main;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.spring.config.appConfig;
import com.spring.model.Employee;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =new AnnotationConfigApplicationContext(appConfig.class);
        Employee emp = context.getBean(Employee.class);
        System.out.println(emp);
        
        
        
        

    }
}