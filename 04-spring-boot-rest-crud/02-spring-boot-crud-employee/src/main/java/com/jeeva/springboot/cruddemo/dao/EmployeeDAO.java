package com.jeeva.springboot.cruddemo.dao;

import com.jeeva.springboot.cruddemo.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findALl();
}
