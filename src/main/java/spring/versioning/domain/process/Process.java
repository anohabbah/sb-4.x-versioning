package spring.versioning.domain.process;

import java.time.LocalDateTime;

public record Process(
    String id,
    String name,
    Category category,
    String createdBy,
    LocalDateTime createdAt,
    String updatedBy,
    LocalDateTime updatedAt
) {

  public enum Category {
    OPERATION,
    REALISATION
  }
}
