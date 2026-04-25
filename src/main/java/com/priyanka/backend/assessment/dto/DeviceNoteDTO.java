package com.priyanka.backend.assessment.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceNoteDTO {

    private Long id;
    private String deviceName;
    private String note;
}
