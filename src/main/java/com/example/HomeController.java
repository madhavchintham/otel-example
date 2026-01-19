package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @GetMapping("/")  
    public String home() {
        logger.info("Home endpoint accessed");
        return "Welcome to the Home Page!";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        logger.info("Greet method called with name: {}", name);
        simulateWork();
        return "Hello, " + name + "!";
    }

    @GetMapping("/slow")
    public String slow() throws InterruptedException{
        logger.info("Slow method called");
        Thread.sleep(500);
        logger.info("Slow method finished");
        return "This was a slow response!";
    }

    private void simulateWork() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Thread was interrupted", e);
        }
    }
}
