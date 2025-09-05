package com.excelr.entity;
import java.time.LocalDate;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Table(name="POST_TBL") @Getter @Setter
public class Post {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String description;
    @Lob private String content;
    @CreationTimestamp private LocalDate createdOn;
    @UpdateTimestamp private LocalDate updatedOn;
    @ManyToOne @JoinColumn(name="user_id")
    private User user;
    @OneToMany(mappedBy="post", cascade=CascadeType.REMOVE)
    private List<Comment> comments;
}