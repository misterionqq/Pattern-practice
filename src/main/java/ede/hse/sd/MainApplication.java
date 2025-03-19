// src/main/java/ede/hse/sd/MainApplication.java
package ede.hse.sd;

import ede.hse.sd.application.ApplicationService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ApplicationService applicationService = context.getBean(ApplicationService.class);
        
        applicationService.run();
    }
}