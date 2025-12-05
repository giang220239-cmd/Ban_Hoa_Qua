package org.example.ban_hoa_qua.entity;

import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "payments")
@Getter @Setter
public class Payment extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "order_id", unique = true, nullable = false)
    private Order order;

    @Column(nullable = false, columnDefinition = "VARCHAR(50) CHARACTER SET utf8mb4")
    private String method;

    @Column(name = "transaction_ref", columnDefinition = "VARCHAR(100)")
    private String transactionRef;

    @Column(precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, columnDefinition = "VARCHAR(20)")
    private String status;
}
