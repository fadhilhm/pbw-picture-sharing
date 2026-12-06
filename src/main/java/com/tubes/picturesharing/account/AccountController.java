package com.tubes.picturesharing.account;

import com.tubes.picturesharing.annotation.RequiredRoles;
import com.tubes.picturesharing.annotation.RequiredSelf;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@ControllerAdvice
public class AccountController {
    @Autowired
    AccountService accountService;

    @ModelAttribute("currentUser")
    public Account globalCurrentUser(HttpSession session) {
        return (Account) session.getAttribute("loggedInUser");
    }

    @GetMapping("/authenticate")
    public String getAuthenticationPage(
            HttpSession session,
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

        account = accountService.registerUserAccount(account);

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

    @RequiredSelf
    @GetMapping("/{userId}/dashboard")
    public String showUserDashboard(
            @PathVariable Integer userId,
            Model model
    ) {
        model.addAttribute("activeTab", "dashboard");
        return "profile/dashboard";
    }

    @RequiredSelf
    @GetMapping("/{userId}/posts")
    public String showUserPosts(
            @PathVariable Integer userId,
            Model model
    ) {
        model.addAttribute("activeTab", "posts");
        return "profile/posts";
    }

    @RequiredSelf
    @GetMapping("/{userId}/reactions")
    public String showUserReactions(
            @PathVariable Integer userId,
            Model model
    ) {
        model.addAttribute("activeTab", "reactions");
        return "profile/reactions";
    }

    @RequiredSelf
    @GetMapping("/{userId}/manage/account")
    public String showUserManageAccount(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account currentAccount =  (Account) session.getAttribute("loggedInUser");
        model.addAttribute("activeTab", "manage");
        model.addAttribute("activeSubtab", "account");
        model.addAttribute("account", currentAccount);
        return "profile/manage_account";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/tags")
    public String showAdminManageTags(
            @PathVariable Integer userId,
            Model model
    ) {
        model.addAttribute("activeTab", "manage");
        model.addAttribute("activeSubtab", "tags");
        return "profile/manage_account";
    }
}
