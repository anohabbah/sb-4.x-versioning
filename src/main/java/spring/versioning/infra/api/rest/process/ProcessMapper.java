package spring.versioning.infra.api.rest.process;

import org.mapstruct.Mapper;
import spring.versioning.domain.process.Process;

@Mapper
public interface ProcessMapper {

  ProcessDto toDto(Process process);

  Process toDomain(CreateProcessDto dto);

}
