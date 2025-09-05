package com.excelr.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.excelr.entity.Comment;
import com.excelr.entity.Post;
import com.excelr.repository.CommentRepository;
import com.excelr.repository.PostRepository;
import com.excelr.service.CommentService;
@Service
public class CommentServiceImpl implements CommentService {
    @Autowired private CommentRepository repo;
    @Autowired private PostRepository postRepo;
    public Comment addComment(Comment c){ return repo.save(c); }
    public List<Comment> getAllComments(){ return repo.findAll(); }
    public List<Comment> getCommentsByPostId(Integer id){
        Post p = postRepo.findById(id).orElseThrow(() -> new RuntimeException("Post Not Found"));
        return repo.findByPost(p);
    }
}