package backend.controller;

import backend.entity.Test;
import backend.service.TestService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin(origins = "http://localhost:4200")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping
    public Test addTest(@RequestBody Test test) {
        return testService.addTest(test);
    }

    @GetMapping
    public List<Test> getAllTests() {
        return testService.getAllTests();
    }

    @GetMapping("/search")
    public List<Test> searchTests(@RequestParam String name) {
        return testService.searchTests(name);
    }

    @DeleteMapping("/{id}")
    public String deleteTest(@PathVariable Long id) {
        testService.deleteTest(id);
        return "Test deleted successfully";
    }
}
