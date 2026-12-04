package com.tubes.picturesharing.account;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AccountController {
    @Autowired
    AccountService accountService;

    @ModelAttribute("keyword")
    public String globalKeyword(@RequestParam(required = false) String keyword) {
        return keyword;
    }

    @GetMapping("/authenticate")
    public String getAuthenticationPage(
            HttpSession session,
            RedirectAttributes attributes,
            Model model) {
        if (session.getAttribute("loggedInUser") != null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("account", new Account());
        return "authentication";
    }

    @PostMapping("/signup")
    public String signUp(
            @Valid @ModelAttribute("account") Account account,
            @RequestParam String confirmPassword,
            BindingResult result,
            RedirectAttributes attributes,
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

    // home is basically dashboard..
    @GetMapping("/{userId}/dashboard")
    public String showUserDashboard(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) return "redirect:/authenticate";

        if ( !loggedInUser.getId().equals(userId)) return "redirect:/" + loggedInUser.getId() + "/dashboard";

        model.addAttribute("currentUser", loggedInUser);

        return "account-dashboard";
    }

    @GetMapping("/{userId}/posts")
    public String showUserPosts(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) return "redirect:/authenticate";

        if ( !loggedInUser.getId().equals(userId)) return "redirect:/" + loggedInUser.getId() + "/dashboard";

        model.addAttribute("currentUser", loggedInUser);

        return "account-posts";
    }

    @GetMapping("/{userId}/reactions")
    public String showUserReactions(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser == null) return "redirect:/authenticate";

        if ( !loggedInUser.getId().equals(userId)) return "redirect:/" + loggedInUser.getId() + "/dashboard";

        model.addAttribute("currentUser", loggedInUser);

        return "account-reactions";
    }
}
