package com.example.interview_preparation;

public class FactoryBuilderDemo {

    public static void main(String[] args) {

        Employee permanentEmployee =
                EmployeeFactory.getEmployee("PERMANENT");

        Employee contractEmployee =
                EmployeeFactory.getEmployee("CONTRACT");

        System.out.println(permanentEmployee);
        System.out.println(contractEmployee);
    }
}

// ==================== MODEL ====================

class Employee {

    private Long id;
    private String name;
    private String department;
    private double salary;

    private Employee(EmployeeBuilder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.department = builder.department;
        this.salary = builder.salary;
    }

    public static class EmployeeBuilder {

        private Long id;
        private String name;
        private String department;
        private double salary;

        public EmployeeBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public EmployeeBuilder name(String name) {
            this.name = name;
            return this;
        }

        public EmployeeBuilder department(String department) {
            this.department = department;
            return this;
        }

        public EmployeeBuilder salary(double salary) {
            this.salary = salary;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}

// ==================== FACTORY ====================

class EmployeeFactory {

    public static Employee getEmployee(String type) {

        if ("PERMANENT".equalsIgnoreCase(type)) {

            return new Employee.EmployeeBuilder()
                    .id(101L)
                    .name("Anuj")
                    .department("Java Backend")
                    .salary(1200000)
                    .build();
        }

        if ("CONTRACT".equalsIgnoreCase(type)) {

            return new Employee.EmployeeBuilder()
                    .id(102L)
                    .name("Rahul")
                    .department("Support")
                    .salary(600000)
                    .build();
        }

        throw new IllegalArgumentException("Invalid Employee Type");
    }
}