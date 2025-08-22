package com.example.womensafety.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import com.example.womensafety.repository.SOSRecordRepository;
import com.example.womensafety.repository.UserRepository;
import com.example.womensafety.entity.SOSRecord;
import java.io.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;

@RestController
@RequestMapping("/api/sos")
public class SOSController {
  private final SOSRecordRepository sosRepo;
  private final UserRepository userRepo;

  @Value("${upload.dir:uploads}")
  private String uploadDir;

  public SOSController(SOSRecordRepository sosRepo, UserRepository userRepo){
    this.sosRepo=sosRepo; this.userRepo=userRepo;
  }

  @PostMapping("/send")
  public ResponseEntity<?> receiveSOS(@RequestParam Long userId,
                                      @RequestParam double lat,
                                      @RequestParam double lon,
                                      @RequestParam(required=false) String note){
    SOSRecord r = new SOSRecord(userId, lat, lon, note);
    sosRepo.save(r);
    // TODO: send SMS to guardians or call external service
    return ResponseEntity.ok("SOS received");
  }

  @PostMapping("/uploadMedia")
  public ResponseEntity<?> uploadMedia(@RequestParam Long userId,
                                       @RequestPart MultipartFile file) throws IOException{
    if(file==null || file.isEmpty()) return ResponseEntity.badRequest().body("file required");
    String name = System.currentTimeMillis() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
    File dir = new File(uploadDir);
    dir.mkdirs();
    File dest = new File(dir, name);
    try (InputStream in = file.getInputStream(); OutputStream out = new FileOutputStream(dest)) {
      in.transferTo(out);
    }
    return ResponseEntity.ok("saved:"+dest.getAbsolutePath());
  }
}
