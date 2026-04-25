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
        return service.createDeviceNote(dto);
    }

    @GetMapping("/{id}")
    public DeviceNoteDTO getById(@PathVariable Long id) {
        return service.getDeviceNoteById(id);
    }

    @GetMapping
    public List<DeviceNoteDTO> getAll() {
        return service.getAllDeviceNotes();
    }

    @PutMapping("/{id}")
    public DeviceNoteDTO update(@PathVariable Long id, @RequestBody DeviceNoteDTO dto) {
        return service.updateDeviceNote(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteDeviceNote(id);
    }
}