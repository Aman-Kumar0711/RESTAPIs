package com.RESTProject.REST_API.controller;

import com.RESTProject.REST_API.dto.AddStudentRequestDTO;
import com.RESTProject.REST_API.dto.StudentDTO;
import com.RESTProject.REST_API.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents(){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id){
        //ResponseEntity se main Status Code bhi bata sakta hoon, kyun ki REST APIs ki baat kar rha hoon main to zaruri hai yeh bhi
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }
    @PostMapping
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody @Valid AddStudentRequestDTO addStudentRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDTO));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id,@RequestBody AddStudentRequestDTO addStudentRequestDTO){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDTO));
    }

    //Patch Mapping ke alag alag tareeke hain, main har field ko update karne ke liye alag alag mappings bana sakta hoon
    //Ya fir id se patch mapping bana loon fir jo update karna ho usko key-value pair mein daal doon
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentPartially(@PathVariable Long id,@RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(studentService.updateStudentPartialy(id,updates));
    }


}
