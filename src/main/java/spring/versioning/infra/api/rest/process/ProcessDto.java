package spring.versioning.infra.api.rest.process;

import spring.versioning.domain.process.Process;
import java.time.LocalDateTime;

public record ProcessDto(
    String id,
    String name,
    Process.Category category,
    String createdBy,
    LocalDateTime createdAt,
    String updatedBy,
    LocalDateTime updatedAt
) {}
