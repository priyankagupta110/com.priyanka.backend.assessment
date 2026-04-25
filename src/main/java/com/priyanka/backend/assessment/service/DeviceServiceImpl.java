package com.priyanka.backend.assessment.service;

import com.priyanka.backend.assessment.dto.DeviceNoteDTO;
import com.priyanka.backend.assessment.entity.DeviceNote;
import com.priyanka.backend.assessment.exception.ResourceNotFoundException;
import com.priyanka.backend.assessment.mapper.DeviceMapper;
import com.priyanka.backend.assessment.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository repository;

    @Override
    public DeviceNoteDTO createDeviceNote(DeviceNoteDTO dto) {

        log.info("Creating new device note for deviceName: {}", dto.getDeviceName());

        DeviceNote saved = repository.save(DeviceMapper.mapDtoToEntity(dto));

        log.info("Device note created successfully with id: {}", saved.getId());

        return DeviceMapper.mapEntityToDto(saved);
    }

    @Override
    public DeviceNoteDTO getDeviceNoteById(Long id) {

        log.info("Fetching device note with id: {}", id);

        DeviceNote note = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Device note not found with id: {}", id);
                    return new ResourceNotFoundException("Device not found with id " + id);
                });

        return DeviceMapper.mapEntityToDto(note);
    }

    @Override
    public List<DeviceNoteDTO> getAllDeviceNotes() {

        log.info("Fetching all device notes");

        List<DeviceNoteDTO> list = repository.findAll()
                .stream()
                .map(DeviceMapper::mapEntityToDto)
                .collect(Collectors.toList());

        log.info("Total device notes fetched: {}", list.size());

        return list;
    }

    @Override
    public DeviceNoteDTO updateDeviceNote(Long id, DeviceNoteDTO dto) {

        log.info("Updating device note with id: {}", id);

        DeviceNote existing = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Cannot update. Device note not found with id: {}", id);
                    return new ResourceNotFoundException("Device not found with id " + id);
                });

        existing.setDeviceName(dto.getDeviceName());
        existing.setNote(dto.getNote());

        DeviceNote updated = repository.save(existing);

        log.info("Device note updated successfully with id: {}", id);

        return DeviceMapper.mapEntityToDto(updated);
    }

    @Override
    public void deleteDeviceNote(Long id) {

        log.info("Deleting device note with id: {}", id);

        DeviceNote existing = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Cannot delete. Device note not found with id: {}", id);
                    return new ResourceNotFoundException("Device not found with id " + id);
                });

        repository.delete(existing);

        log.info("Device note deleted successfully with id: {}", id);
    }
}


