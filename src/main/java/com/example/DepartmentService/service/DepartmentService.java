package com.example.DepartmentService.service;

import com.example.DepartmentService.entity.Department;
import com.example.DepartmentService.mapper.DepartmentMapper;
import com.example.DepartmentService.model.DepartmentRequest;
import com.example.DepartmentService.repository.DepartmentRepository;


import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DepartmentService {

    private static final Logger log = LoggerFactory.getLogger(DepartmentService.class);

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    DepartmentMapper departmentMapper;

    public DeptResponse addDepartment(DepartmentRequest department, String eventId) {

        Department departmentExist = departmentRepository.findUserById(department.getId());
        DeptResponse DeptResponse = new DeptResponse();


        if (null == departmentExist) {
            departmentRepository.save(departmentMapper.mapDepartment(department));
            DeptResponse.setMessage("Department added successfully");
            DeptResponse.setUserId(eventId);
            DeptResponse.setStatus("SUCCESS");
            log.debug("Department added to system");

        } else {
            DeptResponse.setMessage("Department already exists");
            DeptResponse.setUserId(eventId);
            DeptResponse.setStatus("NO_CHANGE");
            log.debug("Department present", department);
        }
        return DeptResponse;

    }
}
