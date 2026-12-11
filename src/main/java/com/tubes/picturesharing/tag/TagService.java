
package com.tubes.picturesharing.tag;

import java.util.List;

import com.tubes.picturesharing.PageResult;
import org.springframework.stereotype.Service;

@Service
public class TagService {

    // Maximum number of tags displayed in the Popular Tags section.
    private static final int POPULAR_TAG_LIMIT = 15;

    // Repository responsible for communicating with the tags table.
    private final TagRepository tagRepository;


    // Constructor injection:
    // Spring automatically provides the TagRepository dependency.
    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }


    
    // 1. GET POPULAR TAGS

    // Retrieves the 15 most popular active tags.
    // Popularity is determined by the number of posts
    // associated with each tag.
    public List<Tag> getPopularTags() {

        return tagRepository.findPopularTags(POPULAR_TAG_LIMIT);
    }



    // 2. SEARCH TAGS

    // Searches for tags based on the keyword provided by the user.
    // Example: "Mobile" can return "MobileLegends".
    public List<Tag> findActiveTags(String keyword) {
        // Ask the repository to find matching active tags.
        return tagRepository.searchActiveByName(keyword);
    }

    //Get tags by post id
    //retrives all active tags attached to a specific post.
    public List<Tag> getTagsByPostId(int postId){
        return tagRepository.findByPostId(postId);
    }

    public PageResult<Tag> findTags(String keyword, int page, int limit) {
        if (keyword == null) keyword = "";

        int totalItems = tagRepository.count(keyword);
        PageResult <Tag> pageResult = PageResult.of(page, limit, totalItems);
        List <Tag> tags = tagRepository.find(keyword, pageResult.getLimit(), pageResult.getOffset());

        return pageResult.withContent(tags);
    }

    //Update existing tag name
    public int updateTagName(Tag oldTag, Tag newTag){
        if(newTag.equals(oldTag)){
            return 0;
        }
        oldTag.setName(newTag.getName());
        return tagRepository.update(oldTag);
    }
    public boolean isNameTaken(String name){
        Tag tag = tagRepository.findByName(name).orElse(null);

        return tag != null;
    }

    public List<Tag> findAll(){
        return tagRepository.findAll();
    }

    public void addTagsToPost(int postId, List<Integer>tagIds){
        if(tagIds==null||tagIds.isEmpty()){
            return;
        }
        for(Integer tagId: tagIds){
            if(tagId!=null){
                tagRepository.addTagToPost(postId, tagId);
            }
        }
    }

    public void deleteTagsByPostId(int postId){
        tagRepository.deleteTagsByPostId(postId);
    }

    public String updateTagName(int id, String rawName) {
        Tag tag = tagRepository.findById(id).orElse(null);
        if (tag == null) {
            return "Tag not found.";
        }

        String cleanName = (rawName == null) ? "" : rawName.trim().replaceFirst("^#+", "");
        if (cleanName.isEmpty()) {
            return "Tag name cannot be empty.";
        }

        Tag existing = tagRepository.findByName(cleanName).orElse(null);
        if (existing != null && existing.getId() != id) {
            return "Tag name is already taken.";
        }

        tag.setName(cleanName);
        tagRepository.update(tag);
        return null;
    }

    public String toggleTagStatus(int id) {
        Tag tag = tagRepository.findById(id).orElse(null);
        if (tag == null) {
            return "Tag not found.";
        }

        tag.setActive(!tag.getActive());
        tagRepository.update(tag);
        return null;
    }
}


