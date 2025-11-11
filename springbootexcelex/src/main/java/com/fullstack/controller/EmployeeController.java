package com.fullstack.controller;

import com.fullstack.entity.Employee;
import com.fullstack.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping(value = "/upload-file",consumes = "multipart/form-data")
    public ResponseEntity<String> uploadFile(@RequestParam("file")MultipartFile multipartFile) throws IOException {

        employeeService.saveData(multipartFile.getInputStream());

        return new ResponseEntity<>("File Uploaded Successfully!",HttpStatus.CREATED);

    }

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll(){
        return new ResponseEntity<>(employeeService.findAll(),HttpStatus.OK);
    }

}
