package com.json;
import java.util.*;
import java.io.*;
import com.csv.Employee;
import com.fasterxml.jackson.databind.ObjectMapper;

public class EmployeeJSONExample {
    public static void main(String[] args) throws Exception {
        String filePath = "employees.json";
        ObjectMapper mapper = new ObjectMapper();

        // Write
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Sinchana", 45000),
                new Employee(2, "Rahul", 55000),
                new Employee(3, "Asha", 60000)
        );
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File(filePath), employees);

        // Read
        List<Employee> readEmployees = Arrays.asList(
                mapper.readValue(new File(filePath), Employee[].class)
        );

        //print
        readEmployees.forEach(System.out::println);
    }
}
