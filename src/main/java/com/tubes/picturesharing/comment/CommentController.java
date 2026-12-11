package com.tubes.picturesharing.comment;

import com.tubes.picturesharing.account.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CommentController {
    @Autowired
    private CommentService commentService;

    @PostMapping("/posts/{postId}/comments")
    public String addComment(@PathVariable("postId") int postId,
                             @RequestParam("text") String text,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        Account user = (Account) model.getAttribute("currentUser");
        if (user == null) {
            return "redirect:/authenticate";
        }

        try {
            commentService.addComment(user, postId, text);
        } catch (IllegalArgumentException e) {
            // Saves the error message only for the next request
            // (thus the post page can show it after the redirect)
            redirectAttributes.addFlashAttribute("commentError", e.getMessage());
        }

        return "redirect:/posts/" + postId;
    }
}