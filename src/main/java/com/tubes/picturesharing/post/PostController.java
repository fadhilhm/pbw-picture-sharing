package com.tubes.picturesharing.post;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.account.Account;

@Controller
public class PostController {
    @Autowired
    private PostService postService;


    @GetMapping ("/posts/{id}")
    public String viewPost(@PathVariable ("id") int id, Model model){
        Account user= (Account) model.getAttribute("currentUser");

        if(user!=null){
            postService.recordView(id, user.getId());
        }
        Post post=postService.findById(id);
        model.addAttribute("post",post);
        return "viewpost";
    }

    @GetMapping ("/posts/new")
    public String createPost(Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        model.addAttribute("post",new Post());
        return "posts/create";
    }

    @PostMapping ("/posts")
    public String createNewPost(@ModelAttribute("post") Post newPost,
                                @RequestParam("image") MultipartFile image,
                                Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authentication";

        }
        postService.createPost(newPost, user, image);
        return "redirect:/home";
    }

    @GetMapping ("posts/{id}/edit")
    public String editPost(@PathVariable("id") int id, Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        Post post=postService.findById(id);
        if(post.getAccount().getId()!=user.getId()){
            return "redirect:/home";
        }
        model.addAttribute("post", post);
        return "posts/edit";
    }

    @PostMapping ("posts/{id}/edit")
    public String updatePost(@PathVariable("id") int id,
                             @ModelAttribute("post") Post updatedPost,
                             @RequestParam(value="image", required=false) MultipartFile image,
                             Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        Post oldPost=postService.findById(id);
        if(oldPost.getAccount().getId()!=user.getId()){
            return "redirect:/home";
        }
        postService.updatePost(oldPost, updatedPost, image);
        return "redirect:/posts/"+id;
    }

    @PostMapping ("posts/{id}/delete")
    public String deletePost(@PathVariable("id") int id, Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authentication";
        }
        Post post=postService.findById(id);
        if(post.getAccount().getId()!=user.getId()){
            return "redirect:/home";
        }
        postService.deletePost(post);
        return "redirect:/home";
    }

    @PostMapping ("posts/{id}/like")
    public String toggleLike(@PathVariable ("id") int id,
                            Model model,
                            @RequestHeader (value="Referer",required=false) String referer){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        postService.toggleLike(id,user);
        return "redirect:" + (referer != null ? referer : "/home");
    }

    @GetMapping("/{accountId}/posts")
    public String listPostsByAccount(@PathVariable("accountId") int accountId, Model model) {
        Account user = (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        PageResult<Post> pageResult = postService.findByAccountId(accountId, 8, 0);
        model.addAttribute("pageResult", pageResult);
        model.addAttribute("posts", postService.findByAccountId(accountId));
        model.addAttribute("accountId",accountId);
        return "accounts/posts";
    }
}
