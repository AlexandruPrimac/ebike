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

import java.util.UUID;

@Slf4j
@Controller
@RequestMapping("/tests/raw-data")
@RequiredArgsConstructor
public class TestRawDataController {

    private final TestPlannedTestService testPlannedTestService;

    @GetMapping("/{id}")
    public ModelAndView getTestDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-raw-data");

        TestPlannedTest test = testPlannedTestService.getPlannedTestById(id);
        modelAndView.addObject("testPlannedTest", TestPlannedTestViewModel.from(test));

        log.info("DataFrames: {}", test.getDataFrames().getFirst().getUuid() + " " + test.getDataFrames().getFirst().getTimestamp());
        log.info("DataPoint: {}", test.getDataFrames().getFirst().getDataPoints().getFirst().getUuid());
        modelAndView.addObject("dataFrames", DataFrameViewModel.fromList(test.getDataFrames()));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

}
