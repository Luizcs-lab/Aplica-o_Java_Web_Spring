package com.systemticket.system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class SystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(SystemApplication.class, args);
	}
//teste
	@GetMapping("/hello")
	public String Ola(@RequestParam(value = "name", defaultValue = "World")String name){
		return String.format("Hello %s", name);
	}

}
