package com.example.demo.admin.impl.Controller;

import com.example.demo.Entity.User;
import com.example.demo.jwt.JwtUtil;
import com.example.demo.user.repo.UserRepository;
import com.example.demo.user.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AppController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String viewHomePage() {
        return "redirect:/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, HttpServletResponse response, Model model) {
        try {
            User user = userRepository.findByEmail(email);
            if (userService.isiAuthenticated(email, password)) {
                String role = user.getRole();
                String token = jwtUtil.generateToken(email, role);
                Cookie jwtCookie = new Cookie("JWT_TOKEN", token);
                jwtCookie.setHttpOnly(true);
                jwtCookie.setMaxAge(60 * 60);
                jwtCookie.setPath("/");
                response.addCookie(jwtCookie);
                if (role.equals("ADMIN")) {
                    return "redirect:/admin/dashboard";
                } else if (role.equals("USER")) {
                    return "redirect:/user/dashboard";
                }
            }
            model.addAttribute("error", "Invalid email or Password");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Invalid email or Password");
            return "login";
        }
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        System.out.println("showRegistrationForm");
        model.addAttribute("user", new User());
        return "register";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @GetMapping("/user/dashboard")
    public String showProduct(HttpServletRequest request) {
        return "product_page";
    }

    @PostMapping("/register/save")
    public String register(@ModelAttribute("user") User user, Model model) {
        User existingUser = userRepository.findByEmail(user.getEmail());
        if (null != existingUser) {
            model.addAttribute("errorMessage", "This email is already registered. Please use a different email.");
            return "register";
        }
        userService.register(user);
        return "redirect:/login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(@ModelAttribute User user, HttpSession session, Model model) {
        String adminEmail = (String) session.getAttribute("loggedInAdmin");
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        model.addAttribute("adminEmail", adminEmail);
        return "Admin_dashboard";
    }

    @GetMapping("/admin/logout")
    public String adminLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @PostMapping("/admin/deleteUser")
    public String userDeletion(@RequestParam("id") Long id) {
        userService.deleteUsersbyId(id);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse response) {
        Cookie jwtcookie = new Cookie("JWT_TOKEN", null);
        jwtcookie.setHttpOnly(true);
        jwtcookie.setMaxAge(0);
        jwtcookie.setPath("/");
        response.addCookie(jwtcookie);
        SecurityContextHolder.clearContext();
        response.setHeader("Location", "/login");
        response.setStatus(HttpServletResponse.SC_FOUND);
        return ResponseEntity.status(HttpStatus.FOUND).build();
    }
}