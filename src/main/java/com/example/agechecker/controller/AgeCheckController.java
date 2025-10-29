package com.example.agechecker.controller;

import com.example.agechecker.service.AgeCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;

@Controller
public class AgeCheckController {
    @Autowired
    private AgeCalculator ageCalculator;

    // 显示首页
    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    // 处理年龄验证
    @PostMapping("/check-age")
    public String checkAge(@RequestParam("birthday") String birthdayStr, Model model) {
        LocalDate birthday = LocalDate.parse(birthdayStr);
        int age = ageCalculator.calculateAge(birthday);
        model.addAttribute("age", age);
        return age >= 18 ? "success" : "denied";
    }
}