package com.excelr.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.excelr.entity.Post;
import com.excelr.repository.PostRepository;
import com.excelr.service.PostService;
@Service
public class PostServiceImpl implements PostService {
    @Autowired private PostRepository repo;
    public Post createPost(Post post){ return repo.save(post); }
    public List<Post> getAllPosts(){ return repo.findAll(); }
    public List<Post> getPostsByUserId(Integer userId){ return repo.findByUserId(userId); }
    public Post getPostById(Integer id){ return repo.findById(id).orElse(null); }
    public void deletePost(Integer id){ repo.deleteById(id); }
    public List<Post> searchPosts(String query){ return repo.findByTitleContainingOrContentContaining(query,query); }
}