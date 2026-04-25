package com.priyanka.backend.assessment.service;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import java.util.List;

public interface DeviceService {

    DeviceNoteDTO createDeviceNote(DeviceNoteDTO deviceNoteDTO);

    DeviceNoteDTO getDeviceNoteById(Long id);

    List<DeviceNoteDTO> getAllDeviceNotes();

    DeviceNoteDTO updateDeviceNote(Long id, DeviceNoteDTO deviceNoteDTO);

    void deleteDeviceNote(Long id);
}
