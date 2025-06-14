package com.codingshuttle.springbootwebmvc.homework.homeworkapp.controller;


import com.codingshuttle.springbootwebmvc.homework.homeworkapp.entity.Department;
import com.codingshuttle.springbootwebmvc.homework.homeworkapp.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService service;

    @GetMapping
    public List<Department> getAllDepartments() {

        return service.getAll();
    }

    @PostMapping
    public Department createDepartment(@Valid @RequestBody Department dept) {

        return service.create(dept);
    }

    @PutMapping
    public Department updateDepartment(@Valid @RequestBody Department dept) {

        return service.update(dept);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {

        service.delete(id);
    }

    @GetMapping("/{id}")
    public Department getDepartment(@PathVariable Long id) {

        return service.getById(id);
    }
}
