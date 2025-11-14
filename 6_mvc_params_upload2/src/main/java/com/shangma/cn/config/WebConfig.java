package com.shangma.cn.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration //这注解标注在类上 表示这个类是个配置类  等价于springmvc.xml文件
@ComponentScan(basePackages = {"com.shangma.cn"})
@EnableWebMvc //等价于 主动配置映射器 和处理器
public class WebConfig implements WebMvcConfigurer {


    /*配置视图解析器*/
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/pages/", ".jsp");
    }


}
