package com.tubes.picturesharing.account;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/account")
public class AccountController {
    @GetMapping({"/", ""})
    public String getAuthenticationForms() {
        return "authentication";
    }

    @PostMapping("/signup")
    public String signUp(
            @Valid @ModelAttribute("user") Account user,
            BindingResult result
    ) {
        return "";
    }

    @PostMapping("/login")
    public String logIn() {
        return "";
    }
}
