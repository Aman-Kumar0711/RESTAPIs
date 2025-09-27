package com.RESTProject.REST_API.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
    //Iss tareeke se bean banane se main configure kar sakta hoon ki kya return ho ya kuchh code kar sakta hoon ek aur tareeka hota hai ki Component ya Service Annotation use karke ho jaaye

}
