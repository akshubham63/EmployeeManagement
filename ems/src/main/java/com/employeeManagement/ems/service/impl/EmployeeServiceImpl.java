package com.employeeManagement.ems.service.impl;

import com.employeeManagement.ems.dto.EmployeeDto;
import com.employeeManagement.ems.entity.Employee;
import com.employeeManagement.ems.mapper.EmployeeMapper;
import com.employeeManagement.ems.repository.EmployeeRepository;
import com.employeeManagement.ems.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }
}
