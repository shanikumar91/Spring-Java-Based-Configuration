package com.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.spring.model.Address;
import com.spring.model.Employee;

@Configuration
public class appConfig {
	@Bean
	public Employee employee() {
		Employee emp = new Employee();
		emp.setId(101);
		emp.setName("Krishna");
		emp.setGender("male");
		return emp;
	}
	@Bean
	public Address address() {
		Address add = new Address();
		add.setCity("Noida");
		add.setState("UP");
		return add;
	}

}
