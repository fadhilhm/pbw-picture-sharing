package com.tubes.picturesharing.account;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.annotation.RequiredRoles;
import com.tubes.picturesharing.annotation.RequiredSelf;
import com.tubes.picturesharing.tag.TagService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@ControllerAdvice
public class AccountController {
    @Autowired
    private AccountService accountService;

    @Autowired
    private TagService tagService;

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
        if (accountService.isUsernameTaken(account.getUsername())) {
            result.rejectValue("username", "error.account", "Username is already taken");
        }
        if (accountService.isEmailTaken(account.getEmail())) {
            result.rejectValue("email", "error.account", "Email is already taken");
        }

        if (result.hasErrors()) {
            return "authentication";
        }

        account = accountService.register(account);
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
        Account account = accountService.login(username, password);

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
    @GetMapping("/{userId}/manage/my-account")
    public String showUserManageSelfAccount(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account currentAccount =  (Account) session.getAttribute("loggedInUser");
        model.addAttribute("activeTab", "manage");
        model.addAttribute("activeSubtab", "my account");
        model.addAttribute("account", currentAccount);
        return "profile/manage_my_account";
    }

    @RequiredSelf
    @PostMapping("/{userId}/manage/my-account/update")
    public String updateSelfAccount(
            @PathVariable Integer userId,
            @RequestParam(required = false) MultipartFile image,
            @ModelAttribute("account") Account newAccount,
            BindingResult result,
            @RequestParam(required = false) String confirmPassword,
            HttpSession session,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        Account oldAccount = (Account) session.getAttribute("loggedInUser");

        // username
        if (newAccount.getUsername() == null || newAccount.getUsername().isBlank()) {
            result.rejectValue("username", "error.account", "Username is required");
        } else if (!oldAccount.getUsername().equalsIgnoreCase(newAccount.getUsername())
                && accountService.isUsernameTaken(newAccount.getUsername())) {
            result.rejectValue("username", "error.account", "Username is already taken");
        }

        // email
        if (newAccount.getEmail() == null || newAccount.getEmail().isBlank()) {
            result.rejectValue("email", "error.account", "Email is required");
        } else if (!oldAccount.getEmail().equalsIgnoreCase(newAccount.getEmail())
                && accountService.isEmailTaken(newAccount.getEmail())) {
            result.rejectValue("email", "error.account", "Email is already taken");
        }

        // name
        if (newAccount.getName() == null || newAccount.getName().isBlank()) {
            result.rejectValue("name", "error.account", "Name is required");
        }

        String newPassword = newAccount.getPassword();
        if (newPassword != null && !newPassword.isBlank() && !newPassword.equals(confirmPassword)) {
            result.rejectValue("password", "error.account", "Passwords do not match");
        }

        if (result.hasErrors()) {
            model.addAttribute("activeTab", "manage");
            model.addAttribute("activeSubtab", "my account");
            return "profile/manage_my_account";
        }

        int rowAffected = accountService.update(oldAccount, newAccount, image);
        redirectAttributes.addFlashAttribute("success", rowAffected == 1);
        return "redirect:/" + userId + "/manage/my-account";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/accounts")
    public String showAdminManageAccounts(
            @PathVariable Integer userId,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "1") Integer page,
            Model model
    ) {
        PageResult<Account> accounts = accountService.getUsers(query, page, 10);

        model.addAttribute("accountList", accounts);
        model.addAttribute("query", query);
        model.addAttribute("activeTab", "manage");
        model.addAttribute("activeSubtab", "accounts");
        return "profile/manage_accounts";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/accounts/{targetId}/toggle")
    public String toggleAccountStatus(
            @PathVariable Integer userId,
            @PathVariable Integer targetId,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "1") Integer page,
            RedirectAttributes redirectAttributes
    ) {
        String error = accountService.toggleAccountStatus(targetId);
        if (error != null) redirectAttributes.addFlashAttribute("errorMessage", error);
        else redirectAttributes.addFlashAttribute("successMessage", "Account status updated");

        redirectAttributes.addAttribute("page", page);
        if (query != null && !query.isBlank()) redirectAttributes.addAttribute("query", query);
        return "redirect:/{userId}/manage/accounts";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/tags")
    public String showAdminManageTags(
            @PathVariable Integer userId,
            Model model
    ) {
//        tagService.

        model.addAttribute("activeTab", "manage");
        model.addAttribute("activeSubtab", "tags");
        return "profile/manage_tags";
    }
}
