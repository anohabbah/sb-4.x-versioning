package spring.versioning.infra.spi.db.process;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProcessDocumentMongoDBRepository extends ReactiveMongoRepository<ProcessDocument, String> {
}
