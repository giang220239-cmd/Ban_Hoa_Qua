package org.example.ban_hoa_qua.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class ProfileController {
    @GetMapping("/profile")
    public String profile(Model model) {
        model.addAttribute("currentPage", "profile");
        return "profile";
    }
}
