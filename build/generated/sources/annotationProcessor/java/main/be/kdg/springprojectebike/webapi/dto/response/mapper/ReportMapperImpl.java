package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.webapi.dto.response.ReportDto;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class ReportMapperImpl implements ReportMapper {

    @Override
    public ReportDto toReportDto(Report report) {
        if ( report == null ) {
            return null;
        }

        UUID uuid = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        uuid = report.getUuid();
        createdAt = report.getCreatedAt();
        updatedAt = report.getUpdatedAt();

        ReportDto reportDto = new ReportDto( uuid, createdAt, updatedAt );

        return reportDto;
    }
}
