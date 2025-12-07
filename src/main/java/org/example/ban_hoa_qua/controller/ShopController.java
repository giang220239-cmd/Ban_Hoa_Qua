package org.example.ban_hoa_qua.controller;

import org.example.ban_hoa_qua.entity.Product;
import org.example.ban_hoa_qua.service.CategoryService;
import org.example.ban_hoa_qua.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
class ShopController {
    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;
    @GetMapping("/shop")
    public String shop(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "9") int size,
                       @RequestParam(required = false) String categoryId,
                       @RequestParam(required = false) Integer maxPrice,
                       @RequestParam(required = false) String filter,
                       @RequestParam(required = false) String q,
                       Model model) {

        Page<Product> productPage;
        if(q != null && !q.isBlank()){
            productPage = productService.searchProductsPage(q,page,size);
        }
         else if ("discount".equals(filter)) {
            // chỉ sản phẩm giảm giá
            productPage = productService.getDiscountProducts(page, size);
        }
        //Thanh cuộn  lọc giá
        else if (maxPrice != null) {
            productPage = productService.getProductsByMaxPrice(maxPrice, page, size);
        }
        //phân trang cho shop
        else if (categoryId != null && !categoryId.isBlank()) {
            productPage = productService.getProductsByCategoryPage(categoryId, page, size);
        } else {
            productPage = productService.getAllProductsPage(page, size);
        }


//        if (categoryId != null && !categoryId.isBlank()) {
//            // lọc theo danh mục
//            productPage = productService.getProductsByCategoryPage(categoryId, page, size);
//        } else {
//            // tất cả sản phẩm
//            productPage = productService.getAllProductsPage(page, size);
//        }
//        //Thanh lọc giá
//        if (maxPrice != null) {
//            productPage = productService.getProductsByMaxPrice(maxPrice, page, size);
//        } else if (categoryId != null && !categoryId.isBlank()) {
//            productPage = productService.getProductsByCategoryPage(categoryId, page, size);
//        } else {
//            productPage = productService.getAllProductsPage(page, size);
//        }
//
//        //phân trang cho shop
//        if (page > productPage.getTotalPages() - 1 && productPage.getTotalPages() > 0) {
//            page = productPage.getTotalPages() - 1;
//            productPage = productService.getAllProductsPage(page, size);
//        }
//        //  // chỉ sản phẩm giảm giá
//        if ("discount".equals(filter)){
//            productPage = productService.getDiscountProducts(page, size);
//        }
//        else{
//            productPage = productService.getAllProductsPage(page, size);
//        }

        model.addAttribute("productPage", productPage);
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("discountProducts",productService.getTop3DiscountProducts());
        model.addAttribute("keyword", q);


        return "shop";
    }

}
