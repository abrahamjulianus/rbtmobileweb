package id.co.xl.rbt.config;

import java.util.List;
//import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PageableArgumentResolver;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;
//import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;
import org.springframework.web.servlet.mvc.method.annotation.ServletWebArgumentResolverAdapter;

import id.co.xl.rbt.interceptor.MsisdnHeaderAuthInterceptor;

@Configuration
@ComponentScan(basePackages = "id.co.xl.rbt")
public class WebConfig extends WebMvcConfigurerAdapter {

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
        PageableArgumentResolver resolver = new PageableArgumentResolver();
        resolver.setFallbackPagable(new PageRequest(1, 12)); //set data di paging 12 item 
        argumentResolvers.add(new ServletWebArgumentResolverAdapter(resolver));
    }
    
    @Bean
    MsisdnHeaderAuthInterceptor msisdnHeaderAuthInterceptor() {
         return new MsisdnHeaderAuthInterceptor();
    }


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(msisdnHeaderAuthInterceptor()).addPathPatterns("/*");
    }

    /*@Bean(name="simpleMappingExceptionResolver")
    public SimpleMappingExceptionResolver
                    createSimpleMappingExceptionResolver() {
      SimpleMappingExceptionResolver r =
                  new SimpleMappingExceptionResolver();

      Properties mappings = new Properties();
      mappings.setProperty("DatabaseException", "databaseError");
      mappings.setProperty("InvalidCreditCardException", "creditCardError");

      r.setExceptionMappings(mappings);  // None by default
      r.setDefaultErrorView("error");    // No default
      r.setExceptionAttribute("ex");     // Default is "exception"
      r.setWarnLogCategory("id.co.xl.rbt");     // No default
      return r;
    }*/

}