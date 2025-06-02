package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.FunctionalOperation;
import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;
import be.kdg.springprojectebike.webapi.dto.response.FunctionalOperationTestDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class FunctionalOperationTestMapperImpl implements FunctionalOperationTestMapper {

    @Override
    public FunctionalOperationTestDto toDto(FunctionalOperationTest functionalOperationTest) {
        if ( functionalOperationTest == null ) {
            return null;
        }

        String operationName = null;
        FunctionStatus functionStatus = null;
        UUID uuid = null;

        operationName = functionalOperationTestFunctionalOperationName( functionalOperationTest );
        functionStatus = functionalOperationTest.getStatus();
        uuid = functionalOperationTest.getUuid();

        FunctionalOperationTestDto functionalOperationTestDto = new FunctionalOperationTestDto( uuid, operationName, functionStatus );

        return functionalOperationTestDto;
    }

    private String functionalOperationTestFunctionalOperationName(FunctionalOperationTest functionalOperationTest) {
        FunctionalOperation functionalOperation = functionalOperationTest.getFunctionalOperation();
        if ( functionalOperation == null ) {
            return null;
        }
        return functionalOperation.getName();
    }
}
