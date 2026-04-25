package com.priyanka.backend.assessment.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "device_note")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceNote {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "device_id")
        private Long deviceId;

        @Column(name = "note")
        private String note;

        @Column(name = "created_by")
        private String createdBy;

        @Column(name = "created_at")
        private LocalDateTime createdAt;
}