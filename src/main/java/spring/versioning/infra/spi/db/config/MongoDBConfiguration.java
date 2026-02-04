package spring.versioning.infra.spi.db.config;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.domain.ReactiveAuditorAware;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import static java.time.LocalDateTime.ofInstant;

@Configuration
@EnableReactiveMongoAuditing
public class MongoDBConfiguration {

  private static final String DEFAULT_TIMEZONE = "Europe/Paris";

  @Bean
  public ReactiveAuditorAware<String> auditorProvider() {
    return () -> Mono.just("system");
  }

  @Bean
  public MongoCustomConversions customConversions() {
    return new MongoCustomConversions(List.of(
        LocalDateTimeToDateConverter.INSTANCE,
        DateToLocalDateTimeConverter.INSTANCE
    ));
  }

  @Slf4j
  private static class LocalDateTimeToDateConverter implements Converter<LocalDateTime, Date> {
    public static final LocalDateTimeToDateConverter INSTANCE = new LocalDateTimeToDateConverter();

    private LocalDateTimeToDateConverter() {}

    @Override
    public @Nullable Date convert(LocalDateTime source) {
      return Date.from(source.atZone(ZoneId.of(DEFAULT_TIMEZONE)).toInstant());
    }
  }

  @Slf4j
  private static class DateToLocalDateTimeConverter implements Converter<Date, LocalDateTime> {
    public static final DateToLocalDateTimeConverter INSTANCE = new DateToLocalDateTimeConverter();

    private DateToLocalDateTimeConverter() {}

    @Override
    public LocalDateTime convert(Date source) {
      return ofInstant(source.toInstant(), ZoneId.of(DEFAULT_TIMEZONE));
    }
  }
}
