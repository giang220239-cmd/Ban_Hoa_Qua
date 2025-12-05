package org.example.ban_hoa_qua.entity;

import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
@Getter @Setter
public class Product extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, columnDefinition = "VARCHAR(200) CHARACTER SET utf8mb4")
    private String name;

    @Column(columnDefinition = "TEXT CHARACTER SET utf8mb4")
    private String description;

    @Column(columnDefinition = "LONGTEXT CHARACTER SET utf8mb4")
    private String content;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "promotion_price", precision = 10, scale = 2)
    private BigDecimal promotionPrice;

    @Column(name = "image_url", columnDefinition = "VARCHAR(255)")
    private String imageUrl;

    @Column(columnDefinition = "VARCHAR(20) CHARACTER SET utf8mb4")
    private String unit;

    @Column(name = "rating_avg")
    private Float ratingAvg = 0f;

    @Column(name = "is_new")
    private Boolean isNew = false;

    @Column(name = "is_featured")
    private Boolean isFeatured = false;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}
