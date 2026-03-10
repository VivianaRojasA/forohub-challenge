package com.aluracursos.forohub;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ForohubApplication {

	public static void main(String[] args) {
        ApplicationContext context =SpringApplication.run(ForohubApplication.class, args);
    }

}
