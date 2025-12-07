package org.example.ban_hoa_qua.repository;

import org.example.ban_hoa_qua.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



import java.util.List;
import java.util.UUID;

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
    //Phân trang cho shop
    Page<Product> findAll (Pageable pageable);
    //Phân trang theo danh mục
    Page<Product> findByCategory_Id(UUID categoryId, Pageable pageable);
    //Lọc sản phẩm theo giá thanh cuộn
    Page<Product> findByPriceLessThanEqual(Integer maxPrice, Pageable pageable);
    //Lấy 3 Sản phẩm giảm giá
    List<Product> findTop3ByPromotionPriceIsNotNullOrderByCreatedAtDesc();
    //Lấy tất cả các sản phẩm giảm giá
    Page<Product> findByPromotionPriceIsNotNull(Pageable pageable);
    // tìm kiếm sản phẩm theo phân trang
    Page<Product> findByNameContaining(String keyword, Pageable pageable);




}
