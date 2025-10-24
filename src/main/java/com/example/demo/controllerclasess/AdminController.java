package com.example.demo.controllerclasess;

import com.example.demo.entities.Admin;
import com.example.demo.repositories.Adminrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private Adminrepository adminRepository;

    // show login page -> /admin/login
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // templates/login.html
    }

    // login POST -> /admin/login
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model) {

        Admin admin = adminRepository.findByEmail(email);
        if (admin != null && admin.getPassword().equals(password)) {
            // redirect so URL becomes /admin/dashboard
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }

    // dashboard -> /admin/dashboard
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // templates/dashboard.html
    }

    // optional: logout mapping (just show login)
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/admin/login";
    }
}
