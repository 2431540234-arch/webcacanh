package com.webcacanh.controller;

import com.webcacanh.entity.Product;
import com.webcacanh.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/CRUD")
    public String showProducts(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "redirect:/admin-CRUD";
    }
}