package org.example;


import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.example.config.WebConfig;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class Main {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat =new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        String contextPath ="";
        String baseDoc=new File("src/main/webApp").getAbsolutePath();

        Context context=tomcat.addContext(contextPath ,baseDoc);

        //ioc container
        AnnotationConfigWebApplicationContext springContext=new AnnotationConfigWebApplicationContext( );
        springContext.register(WebConfig.class);

        //dispatch servlet
        DispatcherServlet dispatcherServlet=new DispatcherServlet(springContext);

        Tomcat.addServlet(context,"disPatcherServlet" ,dispatcherServlet);

        context.addServletMappingDecoded("/" , "disPatcherServlet");


        tomcat.start();

        System.out.println("Tomcate started on port 8080");

        //keep server running
        tomcat.getServer().await();
    }
}