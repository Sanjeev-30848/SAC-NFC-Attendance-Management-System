package com.klef.attendance.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig 
{

    @Bean
    public OpenAPI attendanceAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("SAC Attendance Management System")

                        .description("Attendance Management System for Club Attendance and SAC Organizing Team Attendance")

                        .version("1.0")

                        .contact(new Contact()

                                .name("KL University")

                                .email("klusac@kluniversity.in")))

                .externalDocs(new ExternalDocumentation()

                        .description("API Documentation"));
    }
}