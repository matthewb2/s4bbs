package com.example.board.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        String bearerAuth = "bearerAuth";
        String clientId = "clientId";

        return new OpenAPI()
                .info(new Info()
                        .title("MKSEC Board API")
                        .description("엠케이시큐리티 게시판/회원 API 문서")
                        .version("v1"))
                .components(new Components()
                        .addSecuritySchemes(bearerAuth,
                                new SecurityScheme()
                                        .name(bearerAuth)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("로그인 후 발급받은 accessToken"))
                        .addSecuritySchemes(clientId,
                                new SecurityScheme()
                                        .name("client-id")
                                        .type(SecurityScheme.Type.APIKEY)
                                        .in(SecurityScheme.In.HEADER)
                                        .description("클라이언트 식별자 (예: mksec)")))
                .addSecurityItem(new SecurityRequirement().addList(bearerAuth).addList(clientId));
    }
}
