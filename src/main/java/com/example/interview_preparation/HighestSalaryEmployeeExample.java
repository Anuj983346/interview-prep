package com.example.interview_preparation;

import lombok.Getter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class HighestSalaryEmployeeExample {
    @Getter
    static  class Employee1{
        private  int id;
        private  String name;
        private  double salary;

        @Override
        public String toString() {
            return "Employee{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", salary=" + salary +
                    '}';
        }

        public Employee1(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public void setId(int id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }


        public static void main(String[] args) {
            List<Employee1> employees =
                    Arrays.asList(
                            new Employee1(1,"Anuj",50000),
                            new Employee1(2,"Rahul",70000),
                            new Employee1(3,"Amit",90000),
                            new Employee1(4,"Mohit",60000)
                    );

            Employee1 higestEmpSalary= employees.stream()
                    .max(Comparator.comparing(Employee1 :: getSalary))
                    .orElse(null);

            System.out.println(
                    "Highest Salary Employee : "
                            + higestEmpSalary);
        }
    }
}
