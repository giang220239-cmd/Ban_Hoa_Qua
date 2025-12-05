package org.example.ban_hoa_qua.repository;

import org.example.ban_hoa_qua.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Tìm sản phẩm mới
    List<Product> findByIsNewTrue();
    // Tìm sản phẩm nổi bật
    List<Product> findByIsFeaturedTrue();
    // Tìm sản phẩm theo danh mục
    List<Product> findByCategoryId(Long categoryId);
    // Tìm sản phẩm theo tên (tìm kiếm)
    List<Product> findByNameContaining(String keyword);
}
