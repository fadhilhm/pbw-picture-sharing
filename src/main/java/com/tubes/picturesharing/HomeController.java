package com.tubes.picturesharing;

import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.tag.Tag;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @ModelAttribute("keyword")
    public String globalKeyword(@RequestParam(required = false) String keyword) {
        return keyword;
    }

    @GetMapping({"/", "/home"})
    public String showHomePage(
            @RequestParam(required = false) String keyword,
            HttpSession session,
            Model model) {

        Account loggedInUser = (Account) session.getAttribute("loggedInUser");

        if (loggedInUser != null) {
            model.addAttribute("currentUser", loggedInUser);
        }
        model.addAttribute("popularTag", new Tag(5,"john", true));

        model.addAttribute("keyword", keyword);
        return "home";
    }

    @GetMapping("/error")
    public String showErrorPage() {
        return "error";
    }
}