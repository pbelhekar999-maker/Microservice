package com.example.DepartmentService.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity


@Table(name = "DEPARTMENTS")
public class Department {

    @Id
    @Column(name = "DEPTID")
    private Integer id;

    @Column(name = "DEPTNAME")
    private String deptName;

    @Column(name = "ADDRESS")
    private String departmentAddress;

    public Integer getId() {
        return id;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public void setDepartmentAddress(String departmentAddress) {
        this.departmentAddress = departmentAddress;
    }

    public String getDepartmentAddress() {
        return departmentAddress;
    }
}
