package spring.versioning.infra.api.rest.process;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import spring.versioning.domain.process.ProcessUsecase;
import java.net.URI;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(
    value = "/{version}/processes",
    consumes = MediaType.APPLICATION_JSON_VALUE,
    produces = MediaType.APPLICATION_JSON_VALUE
)
public class ProcessController {

  private final ProcessUsecase usecase;

  private final ProcessMapper mapper;

  @GetMapping(version = "v1")
  public Flux<ProcessDto> findProcesses() {
    return usecase.findProcesses().map(mapper::toDto);
  }

  @PostMapping(version = "v1")
  public ResponseEntity<Mono<ProcessDto>> createProcess(@RequestBody CreateProcessDto dto) {
    log.info("Creating process {}", dto);
    return ResponseEntity.ok(usecase.createProcess(mapper.toDomain(dto)).map(mapper::toDto));
  }

}
