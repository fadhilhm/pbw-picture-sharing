package com.tubes.picturesharing.tag;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.annotation.RequiredRoles;
import com.tubes.picturesharing.annotation.RequiredSelf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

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
        PageResult<Tag> tags = tagService.findTags(
                query == null ? "" : query,
                page,
                10
        );
        model.addAttribute("tagList", tags);
        model.addAttribute("query", query);

        return "profile/manage_tags";
    }
    @PostMapping("/{userId}/manage/tags/{tagId}/edit")
    public String editTag(
            @PathVariable Integer userId,
            @PathVariable Integer tagId,
            @RequestParam("name") String name,
            RedirectAttributes redirectAttributes
    ) {
        // Update tag logic
    }

}
