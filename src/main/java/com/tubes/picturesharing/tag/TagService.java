
package com.tubes.picturesharing.tag;

import java.util.List;

import com.tubes.picturesharing.PageResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

@Service
public class TagService {
    private static final int POPULAR_TAG_LIMIT = 10;

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getPopularTags() {
        return tagRepository.findPopularTags(POPULAR_TAG_LIMIT);
    }

    public List<TagStatistic> findTagStatistic() {
        return tagRepository.findStatistic();
    }

    public Tag findById(int id) {
        return tagRepository.findById(id).orElse(null);
    }

    public List<Tag> findActiveTags(String keyword) {
        return tagRepository.searchActiveByName(keyword);
    }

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

    public Tag create(Tag newTag) {
        if (isNameTaken(newTag.getName())) {
            return null;
        }
        newTag.setActive(true);

        return tagRepository.save(newTag);
    }

    //Update existing tag name
    public int updateTagName(Tag oldTag, Tag newTag) {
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

    public String toggleTagStatus(int targetTagId) {
        Tag target = tagRepository.findById(targetTagId).orElse(null);
        if (target == null) return "Tag not found";

        if (!target.getActive()) {
            Tag existing = tagRepository.findByName(target.getName()).orElse(null);
            if (existing != null && existing.getId() != target.getId()) {
                return "Tag '" + target.getName() + "' is now taken by another active tag.";
            }
        }

        target.setActive(!target.getActive());
        tagRepository.update(target);
        return null;
    }

    public void validateCreation(Tag tag, BindingResult result) {
        if (tag.getName().isEmpty()) {
            result.rejectValue("name", "error.tag", "Tag name is required");
        } else if (isNameTaken(tag.getName())) {
            result.rejectValue("name", "error.tag", "Tag name is already taken");
        }
    }

    public void validateUpdate(Tag oldTag, Tag newTag, BindingResult result) {
        if (!result.hasFieldErrors("name")) {
            if (newTag.getName().isEmpty()) {
                result.rejectValue("name", "error.tag", "Tag name is required");
            } else if (!oldTag.getName().equalsIgnoreCase(newTag.getName()) && isNameTaken(newTag.getName())) {
                result.rejectValue("name", "error.tag", "Tag name is already taken");
            }
        }
    }
    @Transactional
    public int deleteTag(int tagId){
        Tag tag = tagRepository.findById(tagId).orElse(null);
        if(tag==null){
            return 0;
        }
        tagRepository.deleteTagAssociation(tagId);
        return tagRepository.deleteById(tagId);
    }
}


