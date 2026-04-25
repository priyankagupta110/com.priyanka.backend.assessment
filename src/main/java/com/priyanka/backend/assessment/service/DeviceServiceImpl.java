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

        log.info("Creating new device note for deviceId: {}", dto.getDeviceId());

        DeviceNote saved = repository.save(DeviceMapper.mapDtoToEntity(dto));

        return DeviceMapper.mapEntityToDto(saved);
    }

    @Override
    public DeviceNoteDTO getDeviceNoteById(Long id) {

        DeviceNote note = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device note not found with id " + id));

        return DeviceMapper.mapEntityToDto(note);
    }

    @Override
    public List<DeviceNoteDTO> getAllDeviceNotes() {

        return repository.findAll()
                .stream()
                .map(DeviceMapper::mapEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public DeviceNoteDTO updateDeviceNote(Long id, DeviceNoteDTO dto) {

        DeviceNote existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device note not found with id " + id));

        existing.setDeviceId(dto.getDeviceId());
        existing.setNote(dto.getNote());
        existing.setCreatedBy(dto.getCreatedBy());
        existing.setCreatedAt(dto.getCreatedAt());

        return DeviceMapper.mapEntityToDto(repository.save(existing));
    }

    @Override
    public void deleteDeviceNote(Long id) {

        DeviceNote existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device note not found with id " + id));

        repository.delete(existing);
    }
}
