package com.shangma.cn;

import com.shangma.cn.config.WebConfig;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

//这个类等价于web。xml中的配置
public class MyWebApplicationInitializer implements WebApplicationInitializer {
    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {


        AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();

        //等价于加载springmvc。xml配置文件
        context.register(WebConfig.class);

        // Create and register the DispatcherServlet
        DispatcherServlet servlet = new DispatcherServlet(context);
        ServletRegistration.Dynamic registration = servletContext.addServlet("app", servlet);
        //取值大于0 表示tomcat启动起来 就实例化DispatcherServlet  等于0 表示第一次请求时实例化DispatcherServlet
        registration.setLoadOnStartup(1);

        registration.addMapping("/");
    }




//    @Override
//    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
//        /*
//         * location: 文件上传时的临时目录
//         * maxFileSize： 文件上传限制
//         * maxRequestSize：请求最大限制
//         */
//        registration.setMultipartConfig(new MultipartConfigElement(System.getProperty("java.io.tmpdir")));
//    }
}
