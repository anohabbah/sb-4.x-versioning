package spring.versioning.domain.process;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProcessUsecase {

  private final ProcessPort processPort;

  public Flux<Process> findProcesses() {
    return processPort.findProcesses();
  }

  public Mono<Process> createProcess(Process process) {
    return processPort.createProcess(process);
  }
}
