package com.example.womensafety.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String username;
  private String password;
  private String phone;

  // store three guardian numbers as comma-separated for simplicity
  private String guardians; // ex: "9876...,9876...,9876..."

  public User() {}
  public User(String username, String password, String phone, String guardians) {
    this.username = username; this.password = password; this.phone = phone; this.guardians = guardians;
  }
  public Long getId(){return id;}
  public String getUsername(){return username;}
  public void setUsername(String u){this.username=u;}
  public String getPassword(){return password;}
  public void setPassword(String p){this.password=p;}
  public String getPhone(){return phone;}
  public void setPhone(String p){this.phone=p;}
  public String getGuardians(){return guardians;}
  public void setGuardians(String g){this.guardians=g;}
}
