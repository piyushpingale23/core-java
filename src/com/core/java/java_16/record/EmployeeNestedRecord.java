package com.core.java.java_16.record;

public record EmployeeNestedRecord(String name, int age) {

    // 1. Nested Record
    // Implicitly static
    record Address(String city, String country) {
        public void displayAddress() {
            System.out.println("City: " + city);
            System.out.println("Country: " + country);
        }
    }

    // 2. Static Nested Class
    static class Department {
        public void displayDepartment() {
            System.out.println("Department: Software Development");
        }
    }

    // 3. Non-static Inner Class
    class EmployeeDetails {
        public void displayDetails() {
            System.out.println("Employee Name: " + name);
            System.out.println("Employee Age: " + age);
        }
    }
}

// Main class
class NestedRecordMain {

    public static void main(String[] args) {

        // Creating outer Record object
        EmployeeNestedRecord employee = new EmployeeNestedRecord("Piyush", 25);

        // 1. Creating nested Record object
        EmployeeNestedRecord.Address address = new EmployeeNestedRecord.Address("Pune", "India");
        address.displayAddress();

        // 2. Creating static nested class object
        EmployeeNestedRecord.Department department = new EmployeeNestedRecord.Department();
        department.displayDepartment();

        // 3. Creating non-static inner class object
        EmployeeNestedRecord.EmployeeDetails details = employee.new EmployeeDetails();
        details.displayDetails();
    }
}

