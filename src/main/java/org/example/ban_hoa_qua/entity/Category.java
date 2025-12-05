package org.example.ban_hoa_qua.entity;

import org.example.ban_hoa_qua.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "categories")
@SQLDelete(sql = "UPDATE categories SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
@Getter @Setter
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true, columnDefinition = "VARCHAR(100) CHARACTER SET utf8mb4")
    private String name;

    @Column(columnDefinition = "TEXT CHARACTER SET utf8mb4")
    private String description;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;
}
