package com.example.womensafety.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SOSRecord {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Long userId;
  private double latitude;
  private double longitude;
  private String note;
  private LocalDateTime timestamp;

  public SOSRecord() {}
  public SOSRecord(Long userId, double latitude, double longitude, String note) {
    this.userId=userId; this.latitude=latitude; this.longitude=longitude; this.note=note;
    this.timestamp = LocalDateTime.now();
  }
  // getters + setters
  public Long getId(){return id;}
  public Long getUserId(){return userId;}
  public void setUserId(Long u){this.userId=u;}
  public double getLatitude(){return latitude;}
  public void setLatitude(double v){this.latitude=v;}
  public double getLongitude(){return longitude;}
  public void setLongitude(double v){this.longitude=v;}
  public String getNote(){return note;}
  public void setNote(String n){this.note=n;}
  public LocalDateTime getTimestamp(){return timestamp;}
  public void setTimestamp(LocalDateTime t){this.timestamp=t;}
}
