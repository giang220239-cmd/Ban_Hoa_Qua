package org.example.ban_hoa_qua.entity;
import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "contacts")
@Getter @Setter
public class Contact extends BaseEntity {

    @Column(nullable = false, columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String name;

    @Column(nullable = false, columnDefinition = "VARCHAR(100)")
    private String email;

    @Column(nullable = false, columnDefinition = "TEXT CHARACTER SET utf8mb4")
    private String message;
}
