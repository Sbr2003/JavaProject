// src/main/java/com/spring/studentregistration/repository/StudentRepository.java
package com.spring.studentregistration.repository;

import com.spring.studentregistration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
