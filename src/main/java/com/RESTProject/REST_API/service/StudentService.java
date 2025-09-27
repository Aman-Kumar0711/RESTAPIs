package com.RESTProject.REST_API.service;

import com.RESTProject.REST_API.dto.AddStudentRequestDTO;
import com.RESTProject.REST_API.dto.StudentDTO;
import java.util.List;
import java.util.Map;

public interface StudentService {
    StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO);

    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(Long id) ;

    void deleteStudentById(Long id);

    StudentDTO updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO);

    StudentDTO updateStudentPartialy(Long id, Map<String, Object> updates);
}
