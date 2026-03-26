package com.cennavi.core.config;

import com.cennavi.core.filter.WebContextFilter;
import com.cennavi.core.interceptor.CommonInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.ResourceResolver;
import org.springframework.web.servlet.resource.ResourceResolverChain;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by sunpengyan on 2018/12/14.
 */
@Configuration
public class MyWebConfig implements WebMvcConfigurer {

    @Autowired
    private CommonInterceptor commonInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(commonInterceptor).addPathPatterns("/**").excludePathPatterns();
    }

    /**
     * 过滤器两种方案 1.过滤器注册配置类：如下即可
     * 2.注解方式配置过滤器：在自定义过滤器上添加注解 @WebFilter(urlPatterns = {"/*"})  在，Application 中添加@ServletComponentScan
     *
     * @return
     */
    @Bean
    public FilterRegistrationBean filterRegistration() {
        FilterRegistrationBean registration = new FilterRegistrationBean();//新建过滤器注册类
        registration.setFilter(new WebContextFilter());// 添加我们写好的过滤器
        registration.addUrlPatterns("/*");// 设置过滤器的 URL 模式
        return registration;
    }

    /**
     * 添加静态资源访问
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/**").addResourceLocations("classpath:/static/");
        // SpringDoc Swagger UI 静态资源映射
        registry.addResourceHandler("swagger-ui.html")
                .addResourceLocations("classpath:/META-INF/resources/");
        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/");
        
        // 忽略 favicon.ico 请求，避免 404 报错
        registry.addResourceHandler("/favicon.ico")
                .addResourceLocations("classpath:/nonexistent/")
                .setCachePeriod(0);
    }

    /**
     * 跨域
     *
     * @param registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedHeaders("*")
                .allowedMethods("*")
                .allowedOrigins("*");
    }
    
    /**
     * 配置消息转换器，确保默认使用 application/json
     */
    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        // 不修改转换器配置，使用 SpringDoc 默认配置
    }
}
