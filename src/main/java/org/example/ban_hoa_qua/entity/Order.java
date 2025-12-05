package org.example.ban_hoa_qua.entity;

import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "orders")
@Getter @Setter
public class Order extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, columnDefinition = "VARCHAR(20)")
    private String status;

    @Column(name = "total_amount", precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(columnDefinition = "TEXT CHARACTER SET utf8mb4")
    private String note;

    @Column(name = "billing_first_name", columnDefinition = "VARCHAR(50) CHARACTER SET utf8mb4")
    private String billingFirstName;

    @Column(name = "billing_last_name", columnDefinition = "VARCHAR(50) CHARACTER SET utf8mb4")
    private String billingLastName;

    @Column(name = "billing_address", columnDefinition = "VARCHAR(255) CHARACTER SET utf8mb4")
    private String billingAddress;

    @Column(name = "billing_city", columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String billingCity;

    @Column(name = "billing_country", columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String billingCountry;

    @Column(name = "billing_postcode", columnDefinition = "VARCHAR(20)")
    private String billingPostcode;

    @Column(name = "billing_phone", columnDefinition = "VARCHAR(15)")
    private String billingPhone;

    @Column(name = "billing_email", columnDefinition = "VARCHAR(100)")
    private String billingEmail;
}
