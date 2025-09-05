package com.excelr.entity;
import java.time.LocalDate;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Table(name="COMMENT_TBL") @Getter @Setter
public class Comment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;
    @Lob private String content;
    @CreationTimestamp private LocalDate createdOn;
    @ManyToOne @JoinColumn(name="post_id")
    private Post post;
}