package com.priyanka.backend.assessment.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceNoteDTO {

    private Long id;
    private Long deviceId;
    private String note;
    private String createdBy;
    private LocalDateTime createdAt;
}
