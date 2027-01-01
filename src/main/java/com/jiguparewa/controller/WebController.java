package com.jiguparewa.controller;

import com.jiguparewa.model.*;
import com.jiguparewa.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.security.Principal;
import java.time.LocalDate;

@Controller
public class WebController {
 private final UserRepository users;
 private final PigeonRepository pigeons;
 private final CommunityPostRepository posts;
 private final MarketplaceListingRepository listings;
 private final RaceEventRepository races;
 private final PasswordEncoder encoder;

 public WebController(UserRepository u, PigeonRepository p, PasswordEncoder e,
   CommunityPostRepository posts, MarketplaceListingRepository listings, RaceEventRepository races) {
   this.users=u; this.pigeons=p; this.encoder=e; this.posts=posts; this.listings=listings; this.races=races;
 }

 @ModelAttribute("currentUser")
 public AppUser currentUser(Principal principal) {
   if(principal==null) return null;
   return users.findByEmail(principal.getName()).orElse(null);
 }
 @ModelAttribute("memberPigeonCount")
 public int memberPigeonCount(Principal principal) {
   if(principal==null) return 0;
   return pigeons.findByOwnerEmailOrderByIdDesc(principal.getName()).size();
 }

 @GetMapping("/") public String home(Model m, Principal p) {
   if(p!=null) m.addAttribute("recentPosts", posts.findAllByOrderByCreatedAtDesc().stream().limit(3).toList());
   return "index";
 }
 @GetMapping("/profile") public String profile(){return "profile";}
 @PostMapping("/profile/update")
 public String updateProfile(@RequestParam String fullName, @RequestParam(required=false) String location,
   Principal p, RedirectAttributes ra) {
   AppUser user=users.findByEmail(p.getName()).orElseThrow();
   user.setFullName(fullName.trim()); user.setLocation(location); users.save(user);
   ra.addFlashAttribute("message","Your profile has been updated."); return "redirect:/profile";
 }
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/register") public String register(Model m){m.addAttribute("user",new AppUser());return "register";}
 @PostMapping("/register") public String createUser(@ModelAttribute AppUser user, RedirectAttributes ra){
   if(users.findByEmail(user.getEmail()).isPresent()){ra.addFlashAttribute("error","That email is already registered.");return "redirect:/register";}
   user.setPassword(encoder.encode(user.getPassword())); users.save(user); return "redirect:/login?registered";
 }

 @GetMapping("/loft") public String loft(Model m,Principal p){
   var birds=pigeons.findByOwnerEmailOrderByIdDesc(p.getName());
   m.addAttribute("pigeons",birds); m.addAttribute("pigeon",new Pigeon()); m.addAttribute("total",birds.size()); return "loft";
 }
 @PostMapping("/loft/add") public String addPigeon(@ModelAttribute Pigeon pigeon,Principal principal,RedirectAttributes ra){
   var owner=users.findByEmail(principal.getName()).orElseThrow(); pigeon.setOwner(owner); pigeons.save(pigeon);
   ra.addFlashAttribute("message","Pigeon added to your loft."); return "redirect:/loft";
 }
 @PostMapping("/loft/delete/{id}") public String deletePigeon(@PathVariable Long id,Principal p){
   pigeons.findById(id).filter(x->x.getOwner().getEmail().equals(p.getName())).ifPresent(pigeons::delete); return "redirect:/loft";
 }

 @GetMapping("/community") public String community(Model m){
   m.addAttribute("posts",posts.findAllByOrderByCreatedAtDesc()); return "community";
 }
 @PostMapping("/community/post") public String createPost(@RequestParam String content,
   @RequestParam(required=false) String imageUrl, Principal p, RedirectAttributes ra){
   if(content==null || content.isBlank()){ra.addFlashAttribute("error","Write something before publishing.");return "redirect:/community";}
   CommunityPost post=new CommunityPost(); post.setContent(content.trim()); post.setImageUrl(cleanUrl(imageUrl));
   post.setAuthor(users.findByEmail(p.getName()).orElseThrow()); posts.save(post);
   ra.addFlashAttribute("message","Your post is now in the community."); return "redirect:/community";
 }
 @PostMapping("/community/delete/{id}") public String deletePost(@PathVariable Long id, Principal p){
   posts.findById(id).filter(x->x.getAuthor().getEmail().equals(p.getName())).ifPresent(posts::delete); return "redirect:/community";
 }

 @GetMapping("/marketplace") public String marketplace(Model m){
   m.addAttribute("listings",listings.findAllByOrderByCreatedAtDesc()); return "marketplace";
 }
 @PostMapping("/marketplace/add") public String addListing(@RequestParam String title,
   @RequestParam(required=false) String breed, @RequestParam(required=false) String description,
   @RequestParam(required=false) java.math.BigDecimal price, @RequestParam(required=false) String imageUrl,
   Principal p, RedirectAttributes ra){
   MarketplaceListing item=new MarketplaceListing(); item.setTitle(title.trim()); item.setBreed(breed);
   item.setDescription(description); item.setPrice(price); item.setImageUrl(cleanUrl(imageUrl));
   item.setSeller(users.findByEmail(p.getName()).orElseThrow()); listings.save(item);
   ra.addFlashAttribute("message","Your listing has been published."); return "redirect:/marketplace";
 }
 @PostMapping("/marketplace/delete/{id}") public String deleteListing(@PathVariable Long id, Principal p){
   listings.findById(id).filter(x->x.getSeller().getEmail().equals(p.getName())).ifPresent(listings::delete); return "redirect:/marketplace";
 }

 @GetMapping("/races") public String races(Model m){m.addAttribute("races",races.findAllByOrderByEventDateAsc());return "races";}
 @PostMapping("/races/add") public String addRace(@RequestParam String title, @RequestParam(required=false) String location,
   @RequestParam(required=false) LocalDate eventDate, @RequestParam(required=false) Double distanceKm,
   @RequestParam(required=false) String details, Principal p, RedirectAttributes ra){
   RaceEvent race=new RaceEvent(); race.setTitle(title.trim()); race.setLocation(location);
   race.setEventDate(eventDate); race.setDistanceKm(distanceKm); race.setDetails(details);
   race.setOrganizer(users.findByEmail(p.getName()).orElseThrow()); races.save(race);
   ra.addFlashAttribute("message","Race event created."); return "redirect:/races";
 }
 @PostMapping("/races/delete/{id}") public String deleteRace(@PathVariable Long id, Principal p){
   races.findById(id).filter(x->x.getOrganizer().getEmail().equals(p.getName())).ifPresent(races::delete); return "redirect:/races";
 }
 @GetMapping("/blog") public String blog(){return "blog";}
 @GetMapping("/contact") public String contact(){return "contact";}
 private String cleanUrl(String value){
   if(value==null || value.isBlank()) return null;
   String v=value.trim();
   return (v.startsWith("https://") || v.startsWith("http://")) ? v : null;
 }
}
