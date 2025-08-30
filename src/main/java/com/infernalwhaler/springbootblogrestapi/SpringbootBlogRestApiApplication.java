package com.infernalwhaler.springbootblogrestapi;

import com.infernalwhaler.springbootblogrestapi.model.Role;
import com.infernalwhaler.springbootblogrestapi.repository.IRoleRepository;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "Spring Boot Blog App REST API",
        description = "Spring Boot Blog App REST API Doc",
        version = "v1.0",
        contact = @Contact(
                name = "sDeseure",
                email = "deseure.s@gmail.com"
        )
))
public class SpringbootBlogRestApiApplication {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringbootBlogRestApiApplication.class, args);
    }
}
