package com.example.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class AppApplication {
  private final Environment environment;

  public AppApplication(Environment environment) {
    this.environment = environment;
  }

  public static void main(String[] args) {
    SpringApplication.run(AppApplication.class, args);
  }

  @EventListener(ApplicationReadyEvent.class)
  public void onApplicationReady() {
    String port = environment.getProperty("server.port");
    System.out.println("==================================================");
    System.out.println("  Servidor pronto! Acesse em: http://localhost:" + port);
    System.out.println("==================================================");
  }
}
