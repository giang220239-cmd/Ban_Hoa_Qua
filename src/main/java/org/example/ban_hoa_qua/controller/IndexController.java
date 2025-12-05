package org.example.ban_hoa_qua.controller;

import org.example.ban_hoa_qua.entity.Product;
import org.example.ban_hoa_qua.service.CategoryService;
import org.example.ban_hoa_qua.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class IndexController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    @GetMapping("/index")
    public String index(Model model) {
        //Lấy sản phầm nỗi bật hiện tại là lất sản phẩm đầu
        List<Product> all = productService.getAllProducts();
        Product featured = all.isEmpty() ? null : all.get(4);
        model.addAttribute("bannerProduct", featured);
        //Lấy sản phẩm bestseller
        List<Product> bestsellers = productService.getFeaturedProducts();
        model.addAttribute("Bestsellers",bestsellers);
        // Truyền dữ liệu vào view
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("featuredProducts", productService.getFeaturedProducts());
        model.addAttribute("newProducts", productService.getNewProducts());
        model.addAttribute("allProducts", productService.getAllProducts());
        model.addAttribute("currentPage", "index");
        return "index";
    }
    @GetMapping("/search")
    public String search(@RequestParam("q") String keyword, Model model) {
        List<Product> results = productService.searchProducts(keyword);

        model.addAttribute("allProducts", results);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("currentPage", "search");
        model.addAttribute("keyword", keyword);

        return "index"; // tái dùng index để hiển thị kết quả
    }

}
