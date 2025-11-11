package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public void saveData(InputStream file) throws IOException {
       List<Employee> employeeList = new LinkedList<>();

        Workbook workbook = WorkbookFactory.create(file);

        Sheet sheet = workbook.getSheetAt(0);

        sheet.forEach(row->{
            if (row.getRowNum()!=0){
                Employee employee =  new Employee();

                employee.setEmpName(row.getCell(0).getStringCellValue());

                employee.setEmpSalary(row.getCell(1).getNumericCellValue());

                employeeList.add(employee);
            }
        });

        employeeRepository.saveAll(employeeList);

    }

    public List<Employee> findAll(){
        return employeeRepository.findAll();
    }

}
