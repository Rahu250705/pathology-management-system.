package backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "test_orders")
public class TestOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String orderNumber;

    private String patientName;
    private String phoneNumber;
    private LocalDate orderDate;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private Test test;

    public TestOrder() {}

    public Long getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public Test getTest() { return test; }
    public void setTest(Test test) { this.test = test; }
}
