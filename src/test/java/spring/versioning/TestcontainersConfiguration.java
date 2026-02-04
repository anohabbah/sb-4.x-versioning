package spring.versioning;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.devtools.restart.RestartScope;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mongodb.MongoDBContainer;
import org.testcontainers.utility.DockerImageName;

@Slf4j
@Testcontainers
@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfiguration {

  @Container
  static MongoDBContainer mongo = new MongoDBContainer(DockerImageName.parse("mongo:latest"));

  @Bean
  @RestartScope
  @ServiceConnection
  MongoDBContainer mongoDbContainer() {
    return mongo;
  }

}
