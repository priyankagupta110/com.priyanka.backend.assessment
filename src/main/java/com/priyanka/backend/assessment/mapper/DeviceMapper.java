package com.priyanka.backend.assessment.mapper;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import com.priyanka.backend.assessment.entity.DeviceNote;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DeviceMapper {

    public static DeviceNote mapDtoToEntity(DeviceNoteDTO dto) {

        if (dto == null) {
            log.warn("DeviceNoteDTO is null, cannot convert to entity");
            return null;
        }

        log.debug("Mapping DTO to Entity for deviceName: {}", dto.getDeviceName());

        return DeviceNote.builder()
                .id(dto.getId())
                .deviceName(dto.getDeviceName())
                .note(dto.getNote())
                .build();
    }

    public static DeviceNoteDTO mapEntityToDto(DeviceNote entity) {

        if (entity == null) {
            log.warn("DeviceNote entity is null, cannot convert to DTO");
            return null;
        }

        log.debug("Mapping Entity to DTO for id: {}", entity.getId());

        return DeviceNoteDTO.builder()
                .id(entity.getId())
                .deviceName(entity.getDeviceName())
                .note(entity.getNote())
                .build();
    }
}
