package com.tubes.picturesharing.tag;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.annotation.RequiredRoles;
import com.tubes.picturesharing.annotation.RequiredSelf;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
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
        model.addAttribute("tag", new Tag());
        model.addAttribute("stats", tagService.findTagStatistic());
        System.out.println(tagService.findTagStatistic());

        return "profile/manage_tags";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/tags/create")
    public String createTag(
            @PathVariable Integer userId,
            @Valid @ModelAttribute("tag") Tag tag,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        tagService.validateCreation(tag, result);

        if (result.hasErrors()) {
            model.addAttribute("tagList", tagService.findTags(null, 1, 10));
            model.addAttribute("newTag", new Tag());
            return "profile/manage_tags";
        }

        Tag savedTag = tagService.create(tag);
        if (savedTag != null) redirectAttributes.addFlashAttribute("successMessage", "Tag created");
        else redirectAttributes.addFlashAttribute("errorMessage", "Failed to create tag");

        return "redirect:/{userId}/manage/tags";
    }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/tags/{targetId}/update")
    public String updateTag(
            @PathVariable Integer userId,
            @PathVariable Integer targetId,
            @Valid @ModelAttribute Tag newTag,
            BindingResult result,
            @RequestParam(required = false) String query,
            @RequestParam(defaultValue = "1") Integer page,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        Tag oldTag = tagService.findById(targetId);
        if (oldTag == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Tag not found");
            redirectAttributes.addAttribute("page", page);
            if (query != null && !query.isBlank()) redirectAttributes.addAttribute("query", query);
            return "redirect:/{userId}/manage/tags";
        }

        tagService.validateUpdate(oldTag, newTag, result);

        if (result.hasErrors()) {
            model.addAttribute("tagList", tagService.findTags(query, page, 10));
            model.addAttribute("query", query);
            model.addAttribute("tag", new Tag());
            return "profile/manage_tags";
        }

        int rowAffected = tagService.updateTagName(oldTag, newTag);
        if (rowAffected == 1) redirectAttributes.addFlashAttribute("successMessage", "Tag updated");
        else redirectAttributes.addFlashAttribute("errorMessage", "Failed to update tag");

        redirectAttributes.addAttribute("page", page);
        if (query != null && !query.isBlank()) redirectAttributes.addAttribute("query", query);
        return "redirect:/" + userId + "/manage/tags";
    }

    // @RequiredSelf
    // @RequiredRoles(roles = "admin")
    // @PostMapping("/{userId}/manage/tags/{tagId}/toggle-status")
    // public String toggleTagStatus(
    //         @PathVariable Integer userId,
    //         @PathVariable Integer tagId,
    //         @RequestParam(defaultValue = "") String query,
    //         @RequestParam(defaultValue = "1") Integer page,
    //         RedirectAttributes redirectAttributes
    // ) {
    //     String error = tagService.toggleTagStatus(tagId);

    //     if (error != null) redirectAttributes.addFlashAttribute("errorMessage", error);
    //     else redirectAttributes.addFlashAttribute("successMessage", "Tag status updated.");

    //     if (!query.isBlank()) redirectAttributes.addAttribute("query", query);

    //     redirectAttributes.addAttribute("page", page);
    //     return "redirect:/{userId}/manage/tags";
    // }

    @RequiredSelf
    @RequiredRoles(roles = "admin")
    @PostMapping("/{userId}/manage/tags/{tagId}/delete")
    public String toggleTagStatus(
            @PathVariable Integer userId,
            @PathVariable Integer tagId,
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "1") Integer page,
            RedirectAttributes redirectAttributes
    ) {
        int rowsAffected = tagService.deleteTag(tagId);

        if (rowsAffected == 1) redirectAttributes.addFlashAttribute("successMessage", "Tag deleted successfully.");
        else redirectAttributes.addFlashAttribute("errorMessage", "Failed to delete tag.");

        if (!query.isBlank()) redirectAttributes.addAttribute("query", query);

        redirectAttributes.addAttribute("page", page);
        return "redirect:/{userId}/manage/tags";
    }
}