package com.codingshuttle.springbootwebmvc.homework.homeworkapp.repository;

import com.codingshuttle.springbootwebmvc.homework.homeworkapp.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
