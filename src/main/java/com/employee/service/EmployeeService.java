package com.employee.service;

import com.employee.dto.EmployeeDto;
import com.employee.entity.Employee;
import com.employee.exception.ResourceNotFoundException;
import com.employee.repository.EmployeeRepository;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private EmployeeRepository repo;


    EmployeeService(EmployeeRepository repo){
        this.repo=repo;

    }

    Employee mapToEntity(EmployeeDto dto){
        Employee emp=new Employee();

        emp.setName(dto.getName());
        emp.setSirName(dto.getSirName());
        emp.setEmail(dto.getEmail());

        return emp;
    }

    EmployeeDto mapToDto(Employee savedData){
        EmployeeDto sendDataBack=new EmployeeDto();


        sendDataBack.setName(savedData.getName());
        sendDataBack.setSirName(savedData.getSirName());
        sendDataBack.setEmail(savedData.getEmail());


        return sendDataBack;
    }
    public EmployeeDto saveDetails(EmployeeDto dto){
        Employee e1=mapToEntity(dto);
        Employee savedData=repo.save(e1);

        EmployeeDto dtoo= mapToDto(savedData);

        return dtoo;
    }

    public List<EmployeeDto> FindAllRecords(){
        List<Employee> emp=repo.findAll();
       return  emp.stream().map(e->mapToDto(e)).collect(Collectors.toList());

    }

    public void deleteDataById(long id){
       repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Data Not Found"));

        repo.deleteById(id);
    }

public EmployeeDto getDataById(long id){
    Employee emp=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Data Not Found"));

   return mapToDto(emp);
}

public EmployeeDto updateData(long id, EmployeeDto dto){
    Employee emp=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Data Not Found"));

    Employee updateData=mapToEntity(dto);
    updateData.setId(emp.getId());
    Employee updateDataReturned=repo.save(updateData);
    return mapToDto(updateDataReturned);
}
}
