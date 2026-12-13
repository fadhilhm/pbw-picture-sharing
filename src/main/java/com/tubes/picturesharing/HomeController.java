package com.tubes.picturesharing;

import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.post.Post;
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
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "newest") String sort,
            Model model) {
        PageResult<Post> posts = postService.find(keyword,sort, page, 18);

        if (keyword == null || keyword.isBlank()) {
            PageResult<Post> topPosts = postService.find("", "views", 1, 8);
            model.addAttribute("slidePosts", topPosts.getContent());
        }

        model.addAttribute("popularTags", tagService.getPopularTags());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        model.addAttribute("posts", posts);

        return "home";
    }

    @GetMapping("/error")
    public String showErrorPage() {
        return "error";
    }
}