package org.example.ban_hoa_qua.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "users")
@SQLDelete(sql = "UPDATE users SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
@Getter @Setter
public class User extends BaseEntity {

    @Column(nullable = false, unique = true, columnDefinition = "VARCHAR(50) CHARACTER SET utf8mb4")
    private String username;

    @Column(nullable = false, columnDefinition = "VARCHAR(255)")
    private String password;

    @Column(nullable = false, unique = true, columnDefinition = "VARCHAR(100)")
    private String email;

    @Column(name = "full_name", columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String fullName;

    @Column(name = "phone_number", columnDefinition = "VARCHAR(15)")
    private String phoneNumber;

    @Column(columnDefinition = "VARCHAR(20)")
    private String role; // ADMIN / CUSTOMER

    @Column(name = "avatar_url", columnDefinition = "VARCHAR(255)")
    private String avatarUrl;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}
