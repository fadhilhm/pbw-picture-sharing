package com.tubes.picturesharing.post;

import java.time.Instant;
import java.util.List;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.tag.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.tubes.picturesharing.PageResult;
import com.tubes.picturesharing.account.Account;
import com.tubes.picturesharing.file.FileService;

@Service 
public class PostService {
    @Autowired 
    private PostRepository postRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired 
    private FileService fileService;

    public Post createPost(Post newPost,Account currentUser, MultipartFile image){
        newPost.setAccount(currentUser);
        newPost.setCreatedAt(Instant.now());
        String newUrlImage = fileService.saveImage(newPost, image, "posts");
        newPost.setUrlImage(newUrlImage);

        newPost=postRepository.save(newPost);

        return newPost;
    }

    public int updatePost(Post oldPost,Post newPost,MultipartFile image){
        oldPost.setTitle(newPost.getTitle());
        oldPost.setDescription(newPost.getDescription());

        if (image != null && !image.isEmpty()) {
            fileService.deleteImage(oldPost.getUrlImage());
            String newUrlImage = fileService.saveImage(oldPost, image, "posts");
            oldPost.setUrlImage(newUrlImage);
        }

        return postRepository.update(oldPost);
    }

    public int deletePost(Post post){
        return postRepository.deleteById(post.getId());
    }

    public boolean postLikedByUser(int postId, Account currentUser){
        if (currentUser==null){
            return false;
        }
        return postRepository.postLikedByUser(postId, currentUser.getId());
    }

    public int getViewCount(int postId){
        return postRepository.getViewCount(postId);
    }

    public int getLikeCount(int postId){
        return postRepository.getLikeCount(postId);

    }

    public int getCommentCount(int postId){
        return postRepository.getCommentCount(postId);
    }

    public List<Post> findAll(){
        return postRepository.findAll();
    }

    public Post findById(int postId){
        return postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found with id: " + postId));
    }

    public void recordView(int postId,int accountId){
        postRepository.recordView(postId,accountId);
    }

    public void toggleLike(int postId, Account currentUser){
        if(postRepository.postLikedByUser(postId, currentUser.getId())){
            postRepository.removeLike(postId,currentUser.getId());
        }
        else{
            postRepository.addLike(postId,currentUser.getId());
        }
    }

    public List<Post> findByAccountId(int accountId){
        return postRepository.findByAccountId(accountId);
    }

    public PageResult<Post> find(String query, int page, int limit) {
        PostCriteria criteria = PostCriteria.parse(query);

        int totalItems = postRepository.count(criteria);
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);

        List<Post> posts = postRepository.find(criteria, pageResult.getLimit(), pageResult.getOffset());
        for (Post post : posts) {
            post.setTags(tagRepository.findByPostId(post.getId()));
        }

        return pageResult.withContent(posts);
    }

    public PageResult<Post> findPostByLikes(int page, int limit){
        int totalItems = postRepository.countAllPosts();
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findPostByLikesPaginated(pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

    public PageResult<Post> findAll(int page, int limit) {
        int totalItems = postRepository.countAllPosts();
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findAllPaginated(pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

    public PageResult<Post> findByKeyword(String keyword, int page, int limit) {
        int totalItems = postRepository.countByKeyword(keyword);
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findByKeywordPaginated(keyword, pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

    public PageResult<Post> findByAccountId(int accountId, int page, int limit) {
        int totalItems = postRepository.countByAccountId(accountId);
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findByAccountIdPaginated(accountId, pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

    public PageResult<Post> findByViews(int page, int limit) {
        int totalItems = postRepository.countAllPosts();
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findPostByViewsPaginated(pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

    public PageResult<Post> findLikedPostsByAccountId(int accountId, int page, int limit) {
        int totalItems = postRepository.countLikedPostsByAccountId(accountId);
        PageResult<Post> pageResult = PageResult.of(page, limit, totalItems);
        if(totalItems==0){
            return pageResult;
        }
        List<Post> posts = postRepository.findLikedPostsByAccountIdPaginated(accountId, pageResult.getLimit(), pageResult.getOffset());
        return pageResult.withContent(posts);
    }

}
