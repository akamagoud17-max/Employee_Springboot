package com.employee.controller;

import com.employee.dto.EmployeeDto;
import com.employee.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    private EmployeeService service;

    EmployeeController(EmployeeService service){
        this.service=service;

    }

    //http://localhost:8080/api/v1/save
    @PostMapping
    public ResponseEntity<EmployeeDto> saveDetails(@RequestBody EmployeeDto dto){
        EmployeeDto returnData=service.saveDetails(dto);
return new ResponseEntity<>(returnData,HttpStatus.CREATED);
    }

    //http://localhost:8080/api/v1
    @GetMapping
public List<EmployeeDto> findAllRecords(){
       return service.FindAllRecords();

}
//http://localhost:8080/api/v1
@DeleteMapping()
    public ResponseEntity<String> deleteByIdData(@RequestParam long id){
        service.deleteDataById(id);
        return new ResponseEntity<>("data has been deleted",HttpStatus.OK);

}
//http://localhost:8080/api/v1/1
@GetMapping("/{id}")
public ResponseEntity<EmployeeDto> getDataById(@PathVariable long id){
    EmployeeDto dto=service.getDataById(id);
    return new ResponseEntity<>(dto,HttpStatus.OK);
}

//http://localhost:8080/api/v1
@PutMapping("/{id}")
public ResponseEntity<EmployeeDto> updateData(@PathVariable long id, @RequestBody EmployeeDto dto){
    EmployeeDto dtoData=service.updateData(id,dto)   ;
        return new ResponseEntity<>(dtoData, HttpStatus.OK);
}
}
