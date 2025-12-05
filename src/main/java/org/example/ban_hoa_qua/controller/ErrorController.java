package org.example.ban_hoa_qua.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class ErrorController {
    @GetMapping("/404")
    public String checkout(Model model) {
        model.addAttribute("currentPage", "404");
        return "404";
    }
}
