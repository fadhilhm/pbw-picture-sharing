package com.tubes.picturesharing.account;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AccountController {
    @Autowired
    AccountService accountService;

    @GetMapping("/authenticate")
    public String getAuthenticationPage(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/home";
        }

        model.addAttribute("account", new Account());
        return "authentication";
    }

    @PostMapping("/signup")
    public String signUp(
            @Valid @ModelAttribute("account") Account account,
            BindingResult result,
            @RequestParam String confirmPassword,
            HttpSession session
    ) {
        if (!account.getPassword().equals(confirmPassword)) {
            result.rejectValue("password", "error.account", "Passwords do not match");
        }

        if (result.hasErrors()) {
            return "authentication";
        }

        accountService.registerUserAccount(account);

        session.setAttribute("loggedInUser", account);
        return "redirect:/home";
    }

    @PostMapping("/login")
    public String logIn(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        Account account = accountService.loginUserAccount(username, password);

        if (account == null) {
            model.addAttribute("account", new Account());
            model.addAttribute("loginError", "Invalid username or password");
            return "authentication";
        }

        session.setAttribute("loggedInUser", account);
        return "redirect:/home";
    }

    @PostMapping("/logout")
    public String logOut(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }

    // name dashboard or home, same thing
    @GetMapping("/{userId}/home")
    public String showUserDashboard(
            @PathVariable Integer userId,
            @RequestParam(required = false) String keyword,
            HttpSession session,
            Model model
    ) {
        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) return "redirect:/authenticate";

        if ( !loggedInUser.getId().equals(userId)) return "redirect:/" + loggedInUser.getId() + "/home";

        model.addAttribute("currentUser", loggedInUser);
        model.addAttribute("keyword", keyword);

        return "dashboard-home";
    }
}
