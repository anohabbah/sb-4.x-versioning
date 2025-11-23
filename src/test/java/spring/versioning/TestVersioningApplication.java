package spring.versioning;

import org.springframework.boot.SpringApplication;

public class TestVersioningApplication {

  public static void main(String[] args) {
    SpringApplication.from(VersioningApplication::main)
                     .with(TestcontainersConfiguration.class)
                     .run(args);
  }

}
