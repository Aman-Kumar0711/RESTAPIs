package com.RESTProject.REST_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.RESTProject.REST_API.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
