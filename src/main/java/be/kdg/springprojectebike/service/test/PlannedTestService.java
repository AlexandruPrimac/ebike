package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.repository.test.PlannedTestRepository;
import be.kdg.springprojectebike.webapi.dto.PlannedTestDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlannedTestService {

    private final PlannedTestRepository plannedTestRepository;
    private final ModelMapper modelMapper;

    public PlannedTestService(PlannedTestRepository plannedTestRepository, ModelMapper modelMapper) {
        this.plannedTestRepository = plannedTestRepository;
        this.modelMapper = modelMapper;
    }


    public List<PlannedTestDTO> getAllPlannedTests() {
        return plannedTestRepository.findAll().stream()
                .map(plannedTest -> modelMapper.map(plannedTest, PlannedTestDTO.class))
                .toList();
    }
}
