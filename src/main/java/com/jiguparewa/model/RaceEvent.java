package com.jiguparewa.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
public class RaceEvent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String title;
 private String location;
 private LocalDate eventDate;
 private Double distanceKm;
 @Column(length=1500) private String details;
 @ManyToOne(optional=false) private AppUser organizer;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public LocalDate getEventDate(){return eventDate;} public void setEventDate(LocalDate v){eventDate=v;}
 public Double getDistanceKm(){return distanceKm;} public void setDistanceKm(Double v){distanceKm=v;}
 public String getDetails(){return details;} public void setDetails(String v){details=v;}
 public AppUser getOrganizer(){return organizer;} public void setOrganizer(AppUser v){organizer=v;}
}
