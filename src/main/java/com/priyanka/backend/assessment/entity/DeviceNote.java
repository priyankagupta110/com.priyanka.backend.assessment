package com.priyanka.backend.assessment.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "device_notes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceNote {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String deviceName;

        private String note;
}




