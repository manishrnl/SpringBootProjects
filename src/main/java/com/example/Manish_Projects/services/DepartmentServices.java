package com.example.Manish_Projects.services;

import com.example.Manish_Projects.MainApplication;
import com.example.Manish_Projects.dto.DepartmentDTO;
import com.example.Manish_Projects.entity.DepartmentEntity;
import com.example.Manish_Projects.exceptions.ResourceNotFoundException;
import com.example.Manish_Projects.repository.DepartmentRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentServices {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public DepartmentServices(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    public DepartmentDTO createNewDepartments(DepartmentDTO inputDTO) {
        DepartmentEntity toSave = modelMapper.map(inputDTO, DepartmentEntity.class);
        DepartmentEntity saved = departmentRepository.save(toSave);
        return modelMapper.map(saved, DepartmentDTO.class);
    }

    public List<DepartmentDTO> getALlDepartments() {
        List<DepartmentEntity> fetch = departmentRepository.findAll();
        return fetch
                .stream()
                .map(data -> modelMapper.map(data, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    public Optional<DepartmentDTO> getDepartmentById(Long id) {
        return departmentRepository
                .findById(id)
                .map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class));
    }


    public DepartmentDTO updateDepartmentById(Long id, @Valid DepartmentDTO updateDept) {
        ifDepartmentExists(id);
        DepartmentEntity entity = modelMapper.map(updateDept, DepartmentEntity.class);
        entity.setId(id);
        DepartmentEntity toUpdate = departmentRepository.save(entity);
        return modelMapper.map(toUpdate, DepartmentDTO.class);
    }

    private void ifDepartmentExists(Long id) {
        Boolean exists = departmentRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Resource could not be found");
    }

    public DepartmentDTO updatePartialById(Long id, Map<String,Object> updates) {
        ifDepartmentExists(id);
        DepartmentEntity dept = departmentRepository.findById(id).get();
        updates.forEach((fields, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(DepartmentEntity.class
                    , fields);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, dept, value);

        });
        return modelMapper.map(departmentRepository.save(dept), DepartmentDTO.class);

    }

    public boolean deleteById(Long id) {
        ifDepartmentExists(id);
        departmentRepository.deleteById(id);
        return true;
    }
}

