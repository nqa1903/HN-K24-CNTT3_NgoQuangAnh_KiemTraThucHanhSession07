package com.rikkeiedu.student.repository;

import com.rikkeiedu.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
