package backend.repository;

import backend.entity.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByStatus(String status);
    Optional<TestResult> findByOrder_Id(Long orderId);
}