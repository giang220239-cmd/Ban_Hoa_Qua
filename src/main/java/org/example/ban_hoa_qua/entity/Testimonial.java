package org.example.ban_hoa_qua.entity;
import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "testimonials")
@Getter @Setter
public class Testimonial extends BaseEntity {

    @Column(name = "client_name", nullable = false, columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String clientName;

    @Column(columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String profession;

    @Column(nullable = false, columnDefinition = "TEXT CHARACTER SET utf8mb4")
    private String content;

    @Column(name = "image_url", columnDefinition = "VARCHAR(255)")
    private String imageUrl;

    @Column(name = "star_rating")
    private Integer starRating;
}
