package com.example.demo.Controller;

import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
@EnableAutoConfiguration(exclude= DataSourceAutoConfiguration.class)

public class HomeController {
    private UserRepository userRepository;
    @GetMapping("/homepage")
    public String homepage(Model model){
//        User user=snew User();
//        user.setName("Utsav Koul");
//        user.setEmail("koulutsav123@gmail.com");
//        userRepository.save(user);
        model.addAttribute("title","Home Page");
        return "HomePage";
    }
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("title","About Page");
        return "about";
}
    @GetMapping("/signup")
    public String SignUp(Model model){
        model.addAttribute("title","SignUp Page");
        return "SignUp";
    }}
