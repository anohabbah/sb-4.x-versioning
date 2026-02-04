package spring.versioning.infra.spi.db.process;

import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import spring.versioning.domain.process.Process;
import java.time.LocalDateTime;

@Data
@Document(collection = "processes")
public class ProcessDocument {

  @Id
  private String id;
  private String name;
  private Process.Category category;

  // auditing fields
  @CreatedBy private String createdBy;
  @LastModifiedBy private String updatedBy;
  @CreatedDate private LocalDateTime createdAt;
  @LastModifiedDate private LocalDateTime updatedAt;
}
