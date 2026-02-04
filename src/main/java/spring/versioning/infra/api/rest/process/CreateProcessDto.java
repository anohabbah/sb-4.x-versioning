package spring.versioning.infra.api.rest.process;

import spring.versioning.domain.process.Process;

public record CreateProcessDto(String name, Process.Category category) {
}
