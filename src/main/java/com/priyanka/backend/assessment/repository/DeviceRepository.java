package com.priyanka.backend.assessment.repository;


import com.priyanka.backend.assessment.entity.DeviceNote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<DeviceNote, Long> {
}
