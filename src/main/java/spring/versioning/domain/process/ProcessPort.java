package spring.versioning.domain.process;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProcessPort {

  Flux<Process> findProcesses();

  Mono<Process> createProcess(Process process);

}
