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

import java.util.Objects;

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
        accountService.validateRegistration(account, confirmPassword, result);

        if (result.hasErrors()) {
            return "authentication";
        }

        account = accountService.register(account, "user");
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
        return "profile/dashboard";
    }

    @RequiredSelf
    @GetMapping("/{userId}/posts")
    public String showUserPosts(
            @PathVariable Integer userId,
            Model model
    ) {
        return "profile/posts";
    }

    @RequiredSelf
    @GetMapping("/{userId}/reactions")
    public String showUserReactions(
            @PathVariable Integer userId,
            Model model
    ) {
        return "profile/reactions";
    }

    @RequiredSelf
    @GetMapping("/{userId}/manage/my-account")
    public String showUserManageSelfAccount(
            @PathVariable Integer userId,
            HttpSession session,
            Model model
    ) {
        Account currentAccount = (Account) session.getAttribute("loggedInUser");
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
            RedirectAttributes redirectAttributes
    ) {
        Account oldAccount = (Account) session.getAttribute("loggedInUser");
        accountService.validateProfileUpdate(oldAccount, newAccount, confirmPassword, result);

        if (result.hasErrors()) {
            return "profile/manage_my_account";
        }

        int rowAffected = accountService.update(oldAccount, newAccount, image);
        redirectAttributes.addFlashAttribute("success", rowAffected == 1);
        return "redirect:/" + userId + "/manage/my-account";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/users")
    public String showManageUsersPage(
            @PathVariable Integer userId,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "1") Integer page,
            Model model
    ) {
        PageResult<Account> accounts = accountService.getUsers(query, page, 10);

        model.addAttribute("userList", accounts);
        model.addAttribute("query", query);
        return "profile/manage_user";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/users/{targetId}/toggle")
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
    public String showManageTagsPage(
            @PathVariable Integer userId,
            Model model
    ) {
//        tagService.

        return "profile/manage_tags";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/admins")
    public String showManageAdminsPage(
            @PathVariable Integer userId,
            Model model
    ) {
        model.addAttribute("account", new Account());
        return "profile/manage_admin";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/admins/register")
    public String registerAdmin(
            @PathVariable Integer userId,
            @Valid @ModelAttribute("account") Account account,
            BindingResult result,
            @RequestParam String confirmPassword,
            RedirectAttributes redirectAttributes
    ) {
        accountService.validateRegistration(account, confirmPassword, result);

        if (result.hasErrors()) {
            return "profile/manage_admin";
        }

        account = accountService.register(account, "admin");
        redirectAttributes.addFlashAttribute("success", account != null);
        return "redirect:/" + userId + "/manage/admins";
    }
}