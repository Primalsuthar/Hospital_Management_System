package com.example.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.hospital.hello.hello;

@SpringBootApplication
public class HospitalApplication {

	public static void main(String[] args) {

		ApplicationContext context=SpringApplication.run(HospitalApplication.class, args);

		hello obj = context.getBean(hello.class);
		obj.greet();
	}

}
