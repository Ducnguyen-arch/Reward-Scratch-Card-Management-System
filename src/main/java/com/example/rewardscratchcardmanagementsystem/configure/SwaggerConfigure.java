package com.example.rewardscratchcardmanagementsystem.configure;


import io.swagger.v3.oas.models.OpenAPI;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//Open API configuration
@Configuration

public class SwaggerConfigure {
    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "DucAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Hệ thống Thẻ Cào Trúng Thưởng API")
                        .description("API xử lý thẻ cào trúng thưởng:\n" +
                                "- Import thẻ cào từ file CSV\n" +
                                "- Quay thưởng và xác định người thắng\n" +
                                "- Quản lý cache hệ thống")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Duc Dev")
                                .email("nnduc1520@gmail.com.vn")
                                .url("DucLucky.com.vn"))
                        .license(new License()
                                .name("")
                                .url("http://springdoc.org"))
                )
                .addServersItem(new Server()
                        .url("DucLucky.com.vn")
                        .description("Production Server"))
                .addServersItem(new Server()
                        .url("http://localhost:88888")
                        .description("Local Development Server"))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("DucAuth")
                                        .bearerFormat("JWT")
                        )
                );
    }
}
