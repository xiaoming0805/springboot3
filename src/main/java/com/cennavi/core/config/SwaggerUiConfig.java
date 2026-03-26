package com.cennavi.core.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.PostConstruct;

/**
 * Swagger UI 资源配置，动态设置 context-path
 */
@Configuration
@ConditionalOnProperty(name = "springdoc.swagger-ui.enabled", havingValue = "true")
public class SwaggerUiConfig implements WebMvcConfigurer {
    private static final Logger logger = LoggerFactory.getLogger(SwaggerUiConfig.class);
    
    @Value("${server.servlet.context-path:}")
    private String contextPath;
    
    @PostConstruct
    public void init() {
        logger.info("===== Swagger UI Config 初始化，Context Path: {} =====", contextPath);
    }
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 动态配置 Swagger UI 资源映射
        String swaggerUiPath = contextPath.startsWith("/") ? contextPath : "/" + contextPath;
        registry.addResourceHandler(swaggerUiPath + "/swagger-ui/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/springdoc-openapi-ui/");
    }
}
