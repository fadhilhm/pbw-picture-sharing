
package com.tubes.picturesharing.tag;

import java.util.List;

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
    public List<Tag> searchTags(String keyword) {

        // Return an empty list if the search input is empty.
        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        // Remove unnecessary spaces and the hashtag symbol.
        String normalizedKeyword = normalizeTagName(keyword);

        // Make sure the keyword is not empty after normalization.
        if (normalizedKeyword.isBlank()) {
            return List.of();
        }

        // Ask the repository to find matching active tags.
        return tagRepository.searchActiveByName(normalizedKeyword);
    }



    // 3. NORMALIZE TAG NAME

    // Removes the hashtag symbol (#) if the user includes it.
    // Example:
    // "#MobileLegends" becomes "MobileLegends".
    private String normalizeTagName(String tagName) {

        String normalized = tagName.trim();

        if (normalized.startsWith("#")) {
            normalized = normalized.substring(1).trim();
        }

        return normalized;
    }

    //Get tags by post id
    //retrives all active tags attached to a specific post.
    public List<Tag> getTagsByPostId(int postId){
        return tagRepository.findByPostId(postId);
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
}
