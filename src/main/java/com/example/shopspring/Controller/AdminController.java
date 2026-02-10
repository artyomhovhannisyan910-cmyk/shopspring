package com.example.shopspring.Controller;

import com.example.shopspring.model.Product;
import com.example.shopspring.service.CategoryService;
import com.example.shopspring.service.ProductService;
import com.example.shopspring.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
public class AdminController {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final UserService userService;

    @GetMapping("/adminHome")
    public String adminPage(ModelMap modelMap) {
        modelMap.addAttribute("categories", categoryService.findAll());
        modelMap.addAttribute("products", productService.findAll());
        modelMap.addAttribute("users", userService.findAll());
        return "adminHome";

    }

    @PostMapping("/product/add")
    public String addProduct(@ModelAttribute Product product, @RequestParam("pic") MultipartFile multipartFile) {
        productService.save(product, multipartFile);
        return "redirect:/adminHome";

    }

    @GetMapping("/category/delete/{id}")
    public String deleteCategory(@PathVariable Integer id) {
        categoryService.deleteById(id);
        return "redirect:/adminHome";
    }


    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productService.deleteById(id);
        return "redirect:/adminHome";
    }

}

