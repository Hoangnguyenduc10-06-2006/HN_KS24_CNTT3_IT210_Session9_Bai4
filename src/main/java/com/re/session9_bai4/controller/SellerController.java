package com.re.session9_bai4.controller;

import com.re.session9_bai4.model.Seller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/seller")
@SessionAttributes("seller")
public class SellerController {

    @GetMapping("/step1")
    public String step1(Model model) {
        if (!model.containsAttribute("seller")) {
            model.addAttribute("seller", new Seller());
        }
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("seller") Seller seller) {
        return "redirect:/seller/step2";
    }

    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("seller") Seller seller) {
        return "redirect:/seller/step3";
    }


    @GetMapping("/step3")
    public String step3() {
        return "step3";
    }


    @PostMapping("/complete")
    public String complete(@ModelAttribute("seller") Seller seller,
                           SessionStatus status) {

        System.out.println("Thông tin đã được lưu : " + seller);

        status.setComplete();// dọn dẹp để tránh tràn server

        return "success";
    }
}