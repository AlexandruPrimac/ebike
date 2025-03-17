package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.test.Check;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestCheck;
import be.kdg.springprojectebike.service.test.TestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
public class TestController {
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/tests/{id}")
    public String getTestDetails(@PathVariable UUID id, Model model) {
        Test test = testService.getTestById(id);
        List<TestCheck> checkList = new ArrayList<>(test.getCheckList()); // Convert PersistentBag to List

        model.addAttribute("test", test);
        model.addAttribute("checkList", checkList);
        return "test-details";
    }
}