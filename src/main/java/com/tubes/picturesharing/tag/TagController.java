package com.tubes.picturesharing.tag;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.annotation.RequiredRoles;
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
public class TagController {
    @Autowired
    private TagService tagService;

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @GetMapping("/{userId}/manage/tags")
    public String showManageTagsPage(
            @PathVariable Integer userId,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "1") Integer page,
            Model model
    ) {
        PageResult<Tag> tags = tagService.findTags(query, page, 10);
        
        model.addAttribute("tagList", tags);
        model.addAttribute("query", query);

        return "profile/manage_tags";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/tags/{tagId}/edit")
    public String editTag(
            @PathVariable Integer userId,
            @PathVariable Integer tagId,
            @RequestParam("name") String name,
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "1") Integer page,
            RedirectAttributes redirectAttributes
    ) {
        String error = tagService.updateTagName(tagId, name);

        if (error != null) redirectAttributes.addFlashAttribute("errorMessage", error);
        else redirectAttributes.addFlashAttribute("successMessage", "Tag updated.");

        if (!query.isBlank()) redirectAttributes.addAttribute("query", query);

        redirectAttributes.addAttribute("page", page);
        return "redirect:/" + userId + "/manage/tags";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/tags/{tagId}/toggle-status")
    public String toggleTagStatus(
            @PathVariable Integer userId,
            @PathVariable Integer tagId,
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "1") Integer page,
            RedirectAttributes redirectAttributes
    ) {
        String error = tagService.toggleTagStatus(tagId);

        if (error != null) redirectAttributes.addFlashAttribute("errorMessage", error);
        else redirectAttributes.addFlashAttribute("successMessage", "Tag status updated.");

        if (!query.isBlank()) redirectAttributes.addAttribute("query", query);

        redirectAttributes.addAttribute("page", page);
        return "redirect:/" + userId + "/manage/tags";
    }
}