package Java.Interview.employee;

import java.util.List;

public class EmpData {
    public static List<Employee> employees = List.of(
            new Employee(1, "Amit", "IT", 80000, "Male", 28),
            new Employee(3, "Rahul", "IT", 95000, "Male", 35),
            new Employee(5, "Vikas", "IT", 75000, "Male", 26),
            new Employee(8, "Pooja", "IT", 95000, "Female", 31),

            new Employee(2, "Priya", "HR", 60000, "Female", 32),
            new Employee(6, "Sneha", "HR", 85000, "Female", 30),
            new Employee(9, "Karan", "HR", 55000, "Male", 24),

            new Employee(4, "Neha", "Finance", 70000, "Female", 29),
            new Employee(7, "Arjun", "Finance", 90000, "Male", 38),
            new Employee(10, "Anjali", "Finance", 75000, "Female", 27));
}
