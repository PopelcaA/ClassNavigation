package com.project.classnavigation;

import com.project.classnavigation.socket.SocketServerThread;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClassNavigationApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClassNavigationApplication.class, args);
    }

    @Bean
    public CommandLineRunner startSocketServer(SocketServerThread socketServerThread) {
        return args -> {
            socketServerThread.start();
        };
    }
}