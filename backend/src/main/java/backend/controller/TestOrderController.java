package backend.controller;

import backend.entity.TestOrder;
import backend.service.TestOrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class TestOrderController {

    private final TestOrderService orderService;

    public TestOrderController(TestOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{testId}")
    public TestOrder createOrder(
            @PathVariable Long testId,
            @RequestBody TestOrder order) {
        return orderService.createOrder(order, testId);
    }

    @GetMapping
    public List<TestOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/today")
    public List<TestOrder> getTodaysOrders() {
        return orderService.getTodaysOrders();
    }
}
