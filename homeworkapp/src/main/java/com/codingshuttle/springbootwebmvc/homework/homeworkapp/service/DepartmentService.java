package com.codingshuttle.springbootwebmvc.homework.homeworkapp.service;


import com.codingshuttle.springbootwebmvc.homework.homeworkapp.entity.Department;
import com.codingshuttle.springbootwebmvc.homework.homeworkapp.exception.ResourceNotFoundException;
import com.codingshuttle.springbootwebmvc.homework.homeworkapp.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository repository;

    public List<Department> getAll() {
        return repository.findAll();
    }

    public Department create(Department dept) {
        return repository.save(dept);
    }

    public Department update(Department dept) {
        return repository.save(dept);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Department getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }
}
