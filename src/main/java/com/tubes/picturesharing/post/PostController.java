package com.tubes.picturesharing.post;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

import java.util.ArrayList;
import java.util.List;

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
import com.tubes.picturesharing.comment.CommentService;
import com.tubes.picturesharing.comment.CommentView;
import com.tubes.picturesharing.tag.Tag;
import com.tubes.picturesharing.tag.TagService;

@Controller
public class PostController {
    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;
    
    @Autowired
    private TagService tagService;


    @GetMapping ("/posts/{id}")
    public String viewPost(@PathVariable ("id") int id, @RequestParam(defaultValue="1") int page, 
                            @RequestParam(defaultValue="newest") String sort, Model model){
        Account user= (Account) model.getAttribute("currentUser");

        if(user!=null){
            postService.recordView(id, user.getId());
        }
        Post post=postService.findById(id);
        model.addAttribute("post",post);

        boolean newestFirst = !"oldest".equals(sort);
        PageResult<CommentView> comments = commentService.getCommentsForPost(id, page, newestFirst);
        model.addAttribute("comments",comments.getContent());
        model.addAttribute("commentPage",comments);
        model.addAttribute("sort", newestFirst ? "newest":"oldest");

        List<Tag> tags = tagService.getTagsByPostId(post.getId());
        model.addAttribute("tags", tags);

        return "viewpost";
    }

    @GetMapping ("/posts/new")
    public String createPost(Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        model.addAttribute("post",new Post());
        List<Tag> tags = tagService.findActiveTags("");
        model.addAttribute("tags",tags);
        return "post/create";
    }

    @PostMapping ("/posts")
    public String createNewPost(@ModelAttribute("post") Post newPost,
                                @RequestParam("image") MultipartFile image,
                                @RequestParam(value="tagIds",required=false) List<Integer> tagIds,
                                Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";

        }
        Post createdPost=postService.createPost(newPost, user, image);
        tagService.addTagsToPost(createdPost.getId(), tagIds);
        return "redirect:/home";
    }

    @GetMapping ("posts/{id}/edit")
    public String editPost(@PathVariable("id") int id,
                           HttpSession session,
                           Model model){
        Account user= (Account) session.getAttribute("loggedInUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        Post post=postService.findById(id);

        if(!post.getAccount().getId().equals(user.getId())){
            return "redirect:/home";
        }

        List<Tag> tagsList= tagService.getTagsByPostId(post.getId());
        List<Integer> selectedTagIds= new ArrayList<>();
        for(Tag tag : tagsList){
            selectedTagIds.add(tag.getId());
        }

        model.addAttribute("post", post);
        model.addAttribute("tags",tagService.findAll());
        model.addAttribute("selectedTagIds",selectedTagIds);
        return "post/edit";
    }

    @PostMapping ("posts/{id}/edit")
    public String updatePost(@PathVariable("id") int id,
                             @ModelAttribute("post") Post updatedPost,
                             @RequestParam(value="image", required=false) MultipartFile image,
                             @RequestParam(value="tagIds",required=false) List<Integer> tagIds,
                             Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        Post oldPost=postService.findById(id);
        if(!oldPost.getAccount().getId().equals(user.getId())){
            return "redirect:/home";
        }
        postService.updatePost(oldPost, updatedPost, image);
        tagService.deleteTagsByPostId(id);
        tagService.addTagsToPost(oldPost.getId(), tagIds);
        return "redirect:/posts/"+id;
    }

    @PostMapping ("posts/{id}/delete")
    public String deletePost(@PathVariable("id") int id, Model model){
        Account user= (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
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

    @GetMapping("/{userId}/posts")
    public String listPostsByAccount(
            @PathVariable("userId") int accountId,
            @RequestParam(defaultValue = "1") Integer page,
            Model model) {
        Account user = (Account) model.getAttribute("currentUser");
        if(user==null){
            return "redirect:/authenticate";
        }
        PageResult<Post> posts = postService.findByAccountId(accountId, page, 16);
        model.addAttribute("posts", posts);
        return "profile/posts";
    }
}
