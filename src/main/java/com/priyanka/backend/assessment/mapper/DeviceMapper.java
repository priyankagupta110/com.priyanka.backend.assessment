package com.priyanka.backend.assessment.mapper;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import com.priyanka.backend.assessment.entity.DeviceNote;
import java.time.LocalDateTime;

public class DeviceMapper {



        // DTO → ENTITY
        public static DeviceNote mapDtoToEntity(DeviceNoteDTO dto) {

            if (dto == null) {
                return null;
            }

            return DeviceNote.builder()
                    .id(dto.getId())
                    .deviceId(dto.getDeviceId())
                    .note(dto.getNote())
                    .createdBy(dto.getCreatedBy())
                    .createdAt(dto.getCreatedAt())
                    .build();
        }

        // ENTITY → DTO
        public static DeviceNoteDTO mapEntityToDto(DeviceNote entity) {

            if (entity == null) {
                return null;
            }

            return DeviceNoteDTO.builder()
                    .id(entity.getId())
                    .deviceId(entity.getDeviceId())
                    .note(entity.getNote())
                    .createdBy(entity.getCreatedBy())
                    .createdAt(entity.getCreatedAt())
                    .build();
        }
    }