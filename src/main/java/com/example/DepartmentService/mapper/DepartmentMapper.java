package com.example.DepartmentService.mapper;

import com.example.DepartmentService.entity.Department;
import com.example.DepartmentService.model.DepartmentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {


    @Mapping(source = "name", target = "deptName")
    @Mapping(source = "location", target = "departmentAddress")
    Department mapDepartment(DepartmentRequest department);
}
