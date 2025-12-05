package org.example.ban_hoa_qua.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class Shop_detailController {
    @GetMapping("/shop-detail")
    public String shopDetail(Model model) {
        model.addAttribute("currentPage", "shop-detail");
        return "shop-detail";
    }
}
