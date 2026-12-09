package backend.service;

import backend.entity.TestOrder;
import backend.entity.TestResult;
import backend.repository.TestOrderRepository;
import backend.repository.TestResultRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TestResultService {

    private final TestResultRepository resultRepository;
    private final TestOrderRepository orderRepository;

    public TestResultService(TestResultRepository resultRepository,
                             TestOrderRepository orderRepository) {
        this.resultRepository = resultRepository;
        this.orderRepository = orderRepository;
    }

    public TestResult enterResult(Long orderId, TestResult result) {

        TestOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        result.setOrder(order);
        result.setStatus("COMPLETED");
        result.setCompletedAt(LocalDateTime.now());

        return resultRepository.save(result);
    }

    public List<TestResult> getAllResults() {
        return resultRepository.findAll();
    }

    public List<TestResult> getCompletedResults() {
        return resultRepository.findByStatus("COMPLETED");
    }
}
