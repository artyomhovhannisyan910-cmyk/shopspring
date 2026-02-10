package com.example.shopspring.Controller;

import com.example.shopspring.model.User;
import com.example.shopspring.model.UserRole;
import com.example.shopspring.service.CategoryService;
import com.example.shopspring.service.UserService;
import com.example.shopspring.service.security.SpringUser;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.apache.commons.io.FileUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.File;
import java.io.IOException;

@Controller
@RequiredArgsConstructor
public class MainController {
    private final UserService userService;
    private final CategoryService categoryService;

    @Value("${shop.upload.images.directory.path}")
    private String imageDirectoryPath;


    @GetMapping("/")
    public String mainPage(@AuthenticationPrincipal SpringUser userPrincipal, ModelMap modelMap) {
        if (userPrincipal != null) {
            modelMap.addAttribute("user", userPrincipal);
        }
        modelMap.addAttribute("categories", categoryService.findAll());
        return "main";

    }
    @GetMapping("/successLogin")
    public String successLogin(@AuthenticationPrincipal SpringUser springUser, ModelMap modelMap) {
        if (springUser == null) {
            return "redirect:/loginPage";
        }
        if (springUser.getUser().getRole() == UserRole.ADMIN) {
            return "redirect:/adminHome";
        }
        modelMap.addAttribute("categories", categoryService.findAll());
        return "redirect:/";
    }

    @GetMapping("/loginPage")
    public String loginPage(@RequestParam(required = false) String msg, ModelMap modelMap) {
        modelMap.addAttribute("msg", msg);
        return "loginPage";
    }

    @GetMapping("/registerPage")
    public String registerPage(@RequestParam(required = false) String msg, ModelMap modelMap) {
        modelMap.addAttribute("msg", msg);
        return "registerPage";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user) {
        if (userService.findByEmail(user.getEmail()).isPresent()) {
            return "redirect:/registerPage";
        }
        userService.save(user);
        return "redirect:/loginPage";
    }

    @GetMapping("/image/get")
    public @ResponseBody byte[] getImage(@RequestParam("pic_name") String picName) {
        File file = new File(imageDirectoryPath + picName);
        if (file.exists()) {
            try {
                return FileUtils.readFileToByteArray(file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;

    }

}
