package org.example.ban_hoa_qua.service;

import org.example.ban_hoa_qua.entity.Product;
import org.example.ban_hoa_qua.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
}
