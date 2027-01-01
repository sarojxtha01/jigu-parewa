package com.jiguparewa.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class CommunityPost {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=2000) private String content;
 private String imageUrl;
 private LocalDateTime createdAt=LocalDateTime.now();
 @ManyToOne(optional=false) private AppUser author;
 public Long getId(){return id;} public String getContent(){return content;} public void setContent(String v){content=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public AppUser getAuthor(){return author;} public void setAuthor(AppUser v){author=v;}
}
