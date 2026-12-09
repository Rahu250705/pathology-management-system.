package backend.service;

import backend.entity.Test;
import backend.entity.TestOrder;
import backend.repository.TestOrderRepository;
import backend.repository.TestRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TestOrderService {

    private final TestOrderRepository orderRepository;
    private final TestRepository testRepository;

    public TestOrderService(TestOrderRepository orderRepository,
                           TestRepository testRepository) {
        this.orderRepository = orderRepository;
        this.testRepository = testRepository;
    }

    public TestOrder createOrder(TestOrder order, Long testId) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found"));

        order.setTest(test);
        order.setOrderDate(LocalDate.now());
        order.setOrderNumber("ORD-" + UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase());

        return orderRepository.save(order);
    }

    public List<TestOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<TestOrder> getTodaysOrders() {
        return orderRepository.findByOrderDate(LocalDate.now());
    }
}
