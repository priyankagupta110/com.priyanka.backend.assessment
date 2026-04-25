package com.priyanka.backend.assessment.service;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import java.util.List;

public interface DeviceService {

    DeviceNoteDTO createDeviceNote(DeviceNoteDTO dto);

    DeviceNoteDTO getDeviceNoteById(Long id);

    List<DeviceNoteDTO> getAllDeviceNotes();

    DeviceNoteDTO updateDeviceNote(Long id, DeviceNoteDTO dto);

    void deleteDeviceNote(Long id);
}