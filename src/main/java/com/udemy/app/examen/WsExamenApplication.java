package com.udemy.app.examen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication
@EntityScan({"com.udemy.app.commons.alumnos.models.entity", 
			 "com.udemy.app.usuario.models.entity"})
public class WsExamenApplication {

	public static void main(String[] args) {
		SpringApplication.run(WsExamenApplication.class, args);
	}

}
