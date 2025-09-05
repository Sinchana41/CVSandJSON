package com.csv;
import com.opencsv.bean.*;

import java.util.*;
import java.io.*;

public class EmployeeCSVExample {
    public static void main(String[] args) {
        String filePath = "employees.csv";

        // Step 1: Create employees
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Sinchana", 45000),
                new Employee(2, "Rahul", 55000),
                new Employee(3, "Asha", 60000)
        );

        // Step 2: Write employees to CSV
        writeEmployeesToCSV(employees, filePath);

        // Step 3: Read employees back from CSV
        List<Employee> readEmployees = readEmployeesFromCSV(filePath);

        // Step 4: Print employees
       readEmployees.forEach(System.out::println);
    }

    private static void writeEmployeesToCSV(List<Employee> employees, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            StatefulBeanToCsv<Employee> beanToCsv =
                    new StatefulBeanToCsvBuilder<Employee>(writer).build();
            beanToCsv.write(employees);
            System.out.println("Employees written to CSV.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<Employee> readEmployeesFromCSV(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            CsvToBean<Employee> csvToBean = new CsvToBeanBuilder<Employee>(reader)
                                                .withType(Employee.class)
                                                .withIgnoreLeadingWhiteSpace(true)
                                                .build();
            return csvToBean.parse();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
