package backend.controller;

import backend.entity.TestResult;
import backend.service.TestResultService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "http://localhost:4200")
public class TestResultController {
    private final TestResultService resultService;

    public TestResultController(TestResultService resultService) {
        this.resultService = resultService;
    }

    @PostMapping("/{orderId}")
    public TestResult enterResult(@PathVariable Long orderId, @RequestBody TestResult result) {
        return resultService.enterResult(orderId, result);
    }

    @GetMapping
    public List<TestResult> getAllResults() {
        return resultService.getAllResults();
    }

    @GetMapping("/completed")
    public List<TestResult> getCompletedResults() {
        return resultService.getCompletedResults();
    }

    @GetMapping("/order/{orderId}")
    public TestResult getResultByOrder(@PathVariable Long orderId) {
        return resultService.getResultByOrder(orderId);
    }
}