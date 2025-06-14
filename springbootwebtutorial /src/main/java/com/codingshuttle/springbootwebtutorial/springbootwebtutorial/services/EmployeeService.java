package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.services;


import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto.EmployeeDTO;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }



    public Optional<EmployeeDTO> getEmployeeById(Long id) {
//         Optional<EmployeeEntity> employeeEntity= employeeRepository.findById(id);
//
//         return employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity1,EmployeeDTO.class));
        return employeeRepository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDTO.class));

    }




    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee,EmployeeEntity.class);

        EmployeeEntity savedEmployeeEntity = employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity,EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployee() {
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
                .collect(Collectors.toList());
    }


    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO)
    {
        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO,EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }

    public boolean isExitsByEmployeeId(Long employeeId)
    {
        return  employeeRepository.existsById(employeeId);

    }

    public boolean deleteEmployeeById(Long employeeId) {
        boolean exits = isExitsByEmployeeId(employeeId);
        if(!exits) return false;
         employeeRepository.deleteById(employeeId);
         return true;
    }

    public EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        boolean exists = isExitsByEmployeeId(employeeId);
        if (!exists) return null;

        // Get the employee entity
        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();

        // Loop through each field and update via reflection
        updates.forEach((field, value) -> {
            try {
                // Get the field from the EmployeeEntity class
                Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, field);

                if (fieldToBeUpdated != null) {
                    fieldToBeUpdated.setAccessible(true); // allow access to private fields
                    ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
                }
            } catch (Exception e) {
                e.printStackTrace(); // or use proper logging
            }
        });

        // Save the updated entity and return the mapped DTO
        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }

}
