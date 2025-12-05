package org.example.ban_hoa_qua.repository;

import org.example.ban_hoa_qua.entity.Category;
import org.example.ban_hoa_qua.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long>{
    //tìm danh mục theo tên
    Optional<Category> findByName(String name);
}
