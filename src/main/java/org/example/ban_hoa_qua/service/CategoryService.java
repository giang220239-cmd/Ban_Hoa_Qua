package org.example.ban_hoa_qua.service;

import org.example.ban_hoa_qua.entity.Category;
import org.example.ban_hoa_qua.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    //Lấy tất cả danh mục
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    //Lấy danh mục theo id
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }
    //Lưa danh mục
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }
    //Xoá mềm danh mục
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
