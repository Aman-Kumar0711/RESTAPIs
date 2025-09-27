package com.RESTProject.REST_API.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    public StudentDTO() {
    }
    //This No Argument constructor is required by model Mapper
    //NoArgsConstructor annotation bhi use kar sakte hain
}
