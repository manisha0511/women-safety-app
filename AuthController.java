package com.example.womensafety.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.womensafety.repository.UserRepository;
import com.example.womensafety.entity.User;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
  private final UserRepository userRepo;
  public AuthController(UserRepository userRepo){this.userRepo=userRepo;}

  @GetMapping({"/","/login"})
  public String loginPage(){ return "login"; }

  @GetMapping("/signup")
  public String signupPage(){ return "signup"; }

  @PostMapping("/signup")
  public String signup(@RequestParam String username, @RequestParam String password, @RequestParam String phone,
                       @RequestParam String g1, @RequestParam String g2, @RequestParam String g3, Model m){
    String guardians = String.join(",", g1, g2, g3);
    User u = new User(username, password, phone, guardians);
    userRepo.save(u);
    m.addAttribute("msg", "Signup successful. Please login.");
    return "login";
  }

  @PostMapping("/doLogin")
  public String doLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model m){
    var opt = userRepo.findByUsername(username);
    if(opt.isPresent() && opt.get().getPassword().equals(password)){
      session.setAttribute("userId", opt.get().getId());
      return "redirect:/dashboard";
    } else {
      m.addAttribute("error", "Invalid credentials");
      return "login";
    }
  }

  @GetMapping("/dashboard")
  public String dashboard(HttpSession session, Model m){
    Object uid = session.getAttribute("userId");
    if(uid==null) return "redirect:/login";
    var u = userRepo.findById((Long)uid).orElse(null);
    m.addAttribute("user", u);
    return "dashboard";
  }

  @GetMapping("/logout")
  public String logout(HttpSession session){
    session.invalidate();
    return "redirect:/login";
  }
}
