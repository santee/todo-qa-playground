package dev.alexshevnin.todoqaplayground.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    private static final Logger logger = LoggerFactory.getLogger(WebConfig.class);

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Forward root path to index.html
        logger.info("Configuring view controller for root path");
        registry.addViewController("/").setViewName("forward:/index.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // This will forward any request that doesn't match an API route or static resource to the Angular app
        logger.info("Configuring resource handlers");
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/browser/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String resourcePath, Resource location) throws IOException {
                        logger.info("Resolving resource: " + resourcePath);
                        
                        // For root path, return index.html directly
                        if (resourcePath.equals("") || resourcePath.equals("/")) {
                            logger.info("Root path detected, returning index.html directly");
                            return new ClassPathResource("/static/browser/index.html");
                        }
                        
                        Resource resource = location.createRelative(resourcePath);
                        
                        // If the requested resource exists, return it
                        if (resource.exists() && resource.isReadable()) {
                            logger.info("Returning existing resource: " + resourcePath);
                            return resource;
                        }
                        
                        // If the resource doesn't exist, return index.html for Angular routing
                        logger.info("Resource not found, returning index.html for Angular routing");
                        return new ClassPathResource("/static/browser/index.html");
                    }
                });
    }
}