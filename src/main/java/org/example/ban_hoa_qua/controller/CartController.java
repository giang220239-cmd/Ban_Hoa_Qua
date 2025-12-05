package org.example.ban_hoa_qua.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class CartController {
    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("currentPage", "cart");
        return "cart";
    }

}
