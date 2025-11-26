package com.example.DepartmentService.controller;


import com.example.DepartmentService.entity.Department;
import com.example.DepartmentService.model.DepartmentRequest;
import com.example.DepartmentService.service.DeptResponse;
import com.example.DepartmentService.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DepartmentController {

    @Autowired
    DepartmentService departmentService;


    @PostMapping("departments/addDepartment")
    public DeptResponse addDepartment(@RequestBody DepartmentRequest department,
                                      @RequestHeader(name = "eventId", required = true) @NonNull String eventId)
    {
        if(eventId.isEmpty()){
            throw new IllegalArgumentException("Event Id is missing in the request header");
        }
        return departmentService.addDepartment(department,eventId);
    }

}
