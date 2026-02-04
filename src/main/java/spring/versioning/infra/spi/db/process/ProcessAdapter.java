package spring.versioning.infra.spi.db.process;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import spring.versioning.domain.process.Process;
import spring.versioning.domain.process.ProcessPort;
import java.time.ZoneId;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProcessAdapter implements ProcessPort {

  private final ProcessDocumentMongoDBRepository repository;

  private final ProcessDocumentMapper mapper;

  @Override
  public Flux<Process> findProcesses() {
    // update system default time zone to EUROPE/PARIS
    ZoneId.of("Europe/Paris");
    return repository.findAll()
                     .map(mapper::toDomain);
  }

  @Override
  public Mono<Process> createProcess(Process process) {
    return repository.save(mapper.toDocument(process))
                     .log()
                     .map(mapper::toDomain);
  }

}
