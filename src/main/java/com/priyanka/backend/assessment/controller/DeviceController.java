package com.priyanka.backend.assessment.controller;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import com.priyanka.backend.assessment.service.DeviceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
@RequiredArgsConstructor
@Slf4j
public class DeviceController {

    private final DeviceService service;

    @PostMapping
    public DeviceNoteDTO create(@RequestBody DeviceNoteDTO dto) {
        log.info("API: Create device note called");
        return service.createDeviceNote(dto);
    }

    @GetMapping("/{id}")
    public DeviceNoteDTO getById(@PathVariable Long id) {
        log.info("API: Get device note by id: {}", id);
        return service.getDeviceNoteById(id);
    }

    @GetMapping
    public List<DeviceNoteDTO> getAll() {
        log.info("API: Get all device notes called");
        return service.getAllDeviceNotes();
    }

    @PutMapping("/{id}")
    public DeviceNoteDTO update(@PathVariable Long id, @RequestBody DeviceNoteDTO dto) {
        log.info("API: Update device note with id: {}", id);
        return service.updateDeviceNote(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        log.info("API: Delete device note with id: {}", id);
        service.deleteDeviceNote(id);
    }
}
