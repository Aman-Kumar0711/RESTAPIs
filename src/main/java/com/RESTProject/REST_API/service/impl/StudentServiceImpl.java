package com.RESTProject.REST_API.service.impl;

import com.RESTProject.REST_API.dto.AddStudentRequestDTO;
import com.RESTProject.REST_API.dto.StudentDTO;
import com.RESTProject.REST_API.entity.Student;
import com.RESTProject.REST_API.repository.StudentRepository;
import com.RESTProject.REST_API.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        //Yeh to Student return karega but mujhe to StudentDTO chahiye iske liye I will convert this into StudentDTO
        //For that I will use Stream
        List<StudentDTO> studentDTOList=students.stream()
                .map(student->new StudentDTO(student.getId(),student.getName(),student.getEmail())).toList();
        //Stream ki jagah for loop se bhi kar sakte hain
        //yeh jo mapping upar likhi hai usko model mapper library ki help se bhi kar sakte hain...For that I need to create a bean of model mapper
        return studentDTOList;
    }

    @Override
    public StudentDTO createNewStudent(AddStudentRequestDTO addStudentRequestDTO) {
        Student newStudent=modelMapper.map(addStudentRequestDTO,Student.class);
        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exist by id:"+id);
        }
        studentRepository.deleteById(id);

    }

    @Override
    public StudentDTO updateStudent(Long id, AddStudentRequestDTO addStudentRequestDTO) {
        Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student does not exist with id:"+id));
        modelMapper.map(addStudentRequestDTO,student);
        student=studentRepository.save(student);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudentPartialy(Long id, Map<String, Object> updates) {
        Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student does not exist with id:"+id));
        updates.forEach((field,value)->{
            switch(field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported.");
            }
        });
        Student newstudent=studentRepository.save(student);
        return modelMapper.map(student,StudentDTO.class);
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id:"+id));
        return modelMapper.map( student,StudentDTO.class);
    }
}
