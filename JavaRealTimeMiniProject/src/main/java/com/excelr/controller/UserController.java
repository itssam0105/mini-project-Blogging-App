package com.excelr.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.excelr.entity.User;
import com.excelr.service.UserService;
import jakarta.servlet.http.HttpSession;
@Controller
public class UserController {
    @Autowired private UserService userService;
    @GetMapping("/register")
    public String showRegisterPage(Model model){
        model.addAttribute("user",new User());
        return "register";
    }
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user,Model model){
        if(userService.isEmailAlreadyRegistered(user.getEmail())){
            model.addAttribute("error","Email already registered");
            return "register";
        }
        userService.registerUser(user);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String loginPage(Model model){
        model.addAttribute("user",new User());
        return "login";
    }
    @PostMapping("/login")
    public String login(@RequestParam String email,@RequestParam String pwd,HttpSession session,Model model){
        User user=userService.loginUser(email,pwd);
        if(user!=null){ session.setAttribute("user",user); return "redirect:/dashboard"; }
        model.addAttribute("error","Invalid Email or Password");
        return "login";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session){ session.invalidate(); return "redirect:/login"; }
}