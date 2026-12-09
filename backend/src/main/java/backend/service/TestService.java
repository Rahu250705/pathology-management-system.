package backend.service;

import backend.entity.Test;
import backend.repository.TestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TestService {

    private final TestRepository testRepository;

    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public Test addTest(Test test) {
        return testRepository.save(test);
    }

    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    public List<Test> searchTests(String name) {
        return testRepository.findByTestNameContainingIgnoreCase(name);
    }

    public void deleteTest(Long id) {
        testRepository.deleteById(id);
    }
}
