package org.example.ban_hoa_qua.service;

import org.example.ban_hoa_qua.entity.Product;
import org.example.ban_hoa_qua.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {
  @Autowired
  private ProductRepository productRepository;
  //Lấy tất cả sản phẩm
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    //Lấy sản phẩm theo id
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }
    //Lấy sản phẩm nổi bật
    public List<Product> getFeaturedProducts(){
        return productRepository.findByIsFeaturedTrue();
    }
    //Phân trang cho shop
    public Page<Product> getAllProductsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size); // page bắt đầu từ 0
        return productRepository.findAll(pageable);
    }
    //Lấy sản phẩm mới
    public List<Product> getNewProducts(){
        return productRepository.findByIsNewTrue();
    }
    //Lấy sản phẩm theo danh mục
    public List<Product> getProductsByCategory(Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }
    //Tìm kiếm sản phẩm
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }
    //Lưu sản phẩm
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    //Xoá mềm sản phẩm
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
   //Lọc theo danh mục
   public Page<Product> getProductsByCategoryPage(String categoryId, int page, int size) {
       UUID uuid = UUID.fromString(categoryId);
       Pageable pageable = PageRequest.of(page, size);
       return productRepository.findByCategory_Id(uuid, pageable);
   }
   //thanh chọn giá
   public Page<Product> getProductsByMaxPrice(Integer maxPrice, int page, int size) {
       Pageable pageable = PageRequest.of(page, size);
       return productRepository.findByPriceLessThanEqual(maxPrice, pageable);
   }
   //Sản phẩm giảm giá
   public List<Product> getTop3DiscountProducts() {
       return productRepository.findTop3ByPromotionPriceIsNotNullOrderByCreatedAtDesc();
   }
   //Lấy tất cả sản phẩm giảm giá
   public Page<Product> getDiscountProducts(int page, int size) {
       Pageable pageable = PageRequest.of(page, size);
       return productRepository.findByPromotionPriceIsNotNull(pageable);
   }
   //tìm kiếm sản phẩm theo phân trang
    public Page<Product> searchProductsPage(String keyword,int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return  productRepository.findByNameContaining(keyword,pageable);
    }





}
