package com.example.shopspring.Controller;

import com.example.shopspring.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id, ModelMap modelMap) {
        productService.deleteById(id);
        return "redirect:/admin/home";
    }

    @GetMapping("/products/category/{id}")
    public String category(@PathVariable int id, ModelMap modelMap) {
        productService.findAllByCategoryId(id);
        modelMap.addAttribute("products", productService.findAll());
        return "products/products";
    }
    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable int id, ModelMap modelMap) {
        modelMap.addAttribute("product", productService.findById(id));
        return "products/productDetails";
    }
}
