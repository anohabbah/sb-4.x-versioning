package spring.versioning.infra.spi.db.process;

import org.mapstruct.Mapper;
import spring.versioning.domain.process.Process;

@Mapper
public interface ProcessDocumentMapper {

  Process toDomain(ProcessDocument document);

  ProcessDocument toDocument(Process process);

}
