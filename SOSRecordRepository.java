package com.example.womensafety.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.womensafety.entity.SOSRecord;

public interface SOSRecordRepository extends JpaRepository<SOSRecord, Long> {
}
