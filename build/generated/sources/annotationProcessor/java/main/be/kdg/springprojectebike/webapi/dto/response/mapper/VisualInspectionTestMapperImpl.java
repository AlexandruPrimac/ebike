package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.VisualInspection;
import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class VisualInspectionTestMapperImpl implements VisualInspectionTestMapper {

    @Override
    public VisualInspectionTestDto toDto(VisualInspectionTest visualInspectionTest) {
        if ( visualInspectionTest == null ) {
            return null;
        }

        String visualInspectionName = null;
        ConditionStatus conditionStatus = null;
        UUID uuid = null;

        visualInspectionName = visualInspectionTestVisualInspectionName( visualInspectionTest );
        conditionStatus = visualInspectionTest.getStatus();
        uuid = visualInspectionTest.getUuid();

        VisualInspectionTestDto visualInspectionTestDto = new VisualInspectionTestDto( uuid, visualInspectionName, conditionStatus );

        return visualInspectionTestDto;
    }

    private String visualInspectionTestVisualInspectionName(VisualInspectionTest visualInspectionTest) {
        VisualInspection visualInspection = visualInspectionTest.getVisualInspection();
        if ( visualInspection == null ) {
            return null;
        }
        return visualInspection.getName();
    }
}
