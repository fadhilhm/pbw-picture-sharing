package com.tubes.picturesharing;

import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.post.PostService;
import com.tubes.picturesharing.tag.Tag;
import com.tubes.picturesharing.tag.TagService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@ControllerAdvice
public class HomeController {

    @Autowired
    private TagService tagService;

    @Autowired
    private PostService postService;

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
        List<Tag> popularTags = tagService.getPopularTags();
        System.out.println(loggedInUser);
        model.addAttribute("popularTags", popularTags);
        model.addAttribute("keyword", keyword);
        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute("posts", postService.findByKeyword(keyword));
        } else {
            model.addAttribute("posts", postService.findAll());
        }

        
        


        return "home";

        
    }

    @GetMapping("/error")
    public String showErrorPage() {
        return "error";
    }
}