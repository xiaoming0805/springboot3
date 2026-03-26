package com.cennavi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = {
	org.springframework.cloud.autoconfigure.LifecycleMvcEndpointAutoConfiguration.class,
	org.springframework.cloud.autoconfigure.RefreshEndpointAutoConfiguration.class,
	org.springframework.cloud.autoconfigure.RefreshAutoConfiguration.class,
	org.springframework.cloud.client.discovery.simple.SimpleDiscoveryClientAutoConfiguration.class,
	org.springframework.cloud.client.discovery.composite.CompositeDiscoveryClientAutoConfiguration.class
})
@EnableFeignClients(basePackages = {"com.cennavi.search.client.client.feign"})
@OpenAPIDefinition(
	info = @Info(
		title = "后端脚手架工程文档",
		version = "1.0.0",
		description = "API 接口文档"
	),
	servers = {
		@Server(url = "/service_template2", description = "当前服务")
	}
)
public class Application extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	//配置可以使用外置的 tomcat 启动
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(Application.class);
	}
}
