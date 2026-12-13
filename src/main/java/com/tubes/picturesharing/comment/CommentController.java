package com.tubes.picturesharing.comment;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.annotation.RequiredSelf;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CommentController {
    @Autowired
    private CommentService commentService;

    @PostMapping("/posts/{postId}/comments")
    public String addComment(@PathVariable("postId") int postId, @RequestParam("text") String text,
                             Model model, RedirectAttributes redirectAttributes) {
        Account user = (Account) model.getAttribute("currentUser");
        if (user==null) {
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

    @RequiredSelf
    @GetMapping("/{userId}/reactions/comments")
    public String showReceivedComments(@PathVariable Integer userId, @RequestParam(defaultValue = "1") int page,
                                       @RequestParam(defaultValue = "newest") String sort,
                                       Model model) {
        Account user = (Account) model.getAttribute("currentUser");
        if (user == null) {return "redirect:/authenticate";}

        boolean newestFirst = !"oldest".equals(sort);
        PageResult<CommentView> receivedComments = commentService.getReceivedComments(user, page, newestFirst);

        model.addAttribute("receivedComments", receivedComments);
        model.addAttribute("sort", newestFirst ? "newest" : "oldest");

        return "profile/received_comments";
    }
}