package com.jiguparewa.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
public class MarketplaceListing {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 private String breed;
 @Column(length=1500) private String description;
 private BigDecimal price;
 private String imageUrl;
 private LocalDateTime createdAt=LocalDateTime.now();
 @ManyToOne(optional=false) private AppUser seller;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getBreed(){return breed;} public void setBreed(String v){breed=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public AppUser getSeller(){return seller;} public void setSeller(AppUser v){seller=v;}
}
