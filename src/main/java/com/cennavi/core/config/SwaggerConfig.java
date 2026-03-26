package com.cennavi.core.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Configuration
public class SwaggerConfig implements WebMvcConfigurer {
    private static final Logger logger = LoggerFactory.getLogger(SwaggerConfig.class);
    
    @Value("${server.servlet.context-path:}")
    private String contextPath;
    
    @Value("${swagger.title:API 文档}")
    private String title;
    
    @Value("${swagger.version:1.0.0}")
    private String version;
    
    @Value("${swagger.author:}")
    private String author;
    
    @Value("${swagger.email:}")
    private String email;
    
    public SwaggerConfig() {
        logger.info("===== SpringDoc OpenAPI Config 初始化 =====");
    }
    
    @PostConstruct
    public void init() {
        logger.info("===== Context Path: {} =====", contextPath);
    }
    
    @Bean
    public OpenAPI customOpenAPI() {
        logger.info("===== 创建 OpenAPI Bean =====");
        String serverUrl = contextPath.startsWith("/") ? contextPath : "/" + contextPath;
        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .version(version)
                        .contact(new Contact().name(author).email(email))
                        .description(title + "接口文档")
                        .license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0")))
                .addServersItem(new Server().url(serverUrl).description("当前服务"))
                .schemaRequirement("token", new SecurityScheme()
                        .type(SecurityScheme.Type.APIKEY)
                        .name("token")
                        .in(SecurityScheme.In.QUERY));
    }
    
    @Bean
    public GroupedOpenApi allApi() {
        return GroupedOpenApi.builder()
                .group("all")
                .pathsToMatch("/**")
                .build();
    }
}
