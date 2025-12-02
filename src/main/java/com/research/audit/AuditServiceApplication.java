package com.research.audit;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuditServiceApplication {
    
    public static void main(String[] args) {
    	// Force correct timezone for JVM
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        System.out.println("JVM DEFAULT TIMEZONE = " + TimeZone.getDefault().getID());
        
        SpringApplication.run(AuditServiceApplication.class, args);
    }
}

