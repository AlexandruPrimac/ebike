package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestPlannedTestService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/tests/raw-data")
@RequiredArgsConstructor
public class TestRawDataController {

    private final TestPlannedTestService testPlannedTestService;

    @GetMapping("/{id}")
    public ModelAndView getTestDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-raw-data");

        TestPlannedTest testPlannedTest = testPlannedTestService.getPlannedTestById(id);

        List<DataFrameViewModel> dataFrames = DataFrameViewModel.fromList(testPlannedTest.getDataFrames());

        modelAndView.addObject("testPlannedTest", TestPlannedTestViewModel.from(testPlannedTest));
        modelAndView.addObject("testUuid", testPlannedTest.getTest().getUuid());
        modelAndView.addObject("reportUuid", testPlannedTest.getReport().getUuid());
        modelAndView.addObject("headers", extractHeaders(dataFrames));
        modelAndView.addObject("dataFrames", DataFrameViewModel.fromList(testPlannedTest.getDataFrames()));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    // TEMP
    private List<String> extractHeaders(List<DataFrameViewModel> dataFrames) {
        if (dataFrames == null || dataFrames.isEmpty()) {
            return Collections.emptyList();
        }

        return dataFrames.stream()
                .flatMap(frame -> frame.dataPoints().stream())
                .map(DataPointViewModel::name)
                .distinct()
                .collect(Collectors.toList());
    }
}
