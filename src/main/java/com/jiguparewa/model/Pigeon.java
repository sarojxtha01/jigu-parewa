package com.jiguparewa.model;
import jakarta.persistence.*;
@Entity
public class Pigeon {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String breed; private String color; private Integer age;
 private Double bestFlightHours; private String notes; private String photoUrl;
 @ManyToOne(optional=false) private AppUser owner;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getBreed(){return breed;} public void setBreed(String v){breed=v;}
 public String getColor(){return color;} public void setColor(String v){color=v;}
 public Integer getAge(){return age;} public void setAge(Integer v){age=v;}
 public Double getBestFlightHours(){return bestFlightHours;} public void setBestFlightHours(Double v){bestFlightHours=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
 public String getPhotoUrl(){return photoUrl;} public void setPhotoUrl(String v){photoUrl=v;}
 public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;}
}
