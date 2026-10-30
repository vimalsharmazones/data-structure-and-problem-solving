package Java.Interview.employee.noCollect;

import java.util.Comparator;
import java.util.Optional;

import Java.Interview.employee.EmpData;
import Java.Interview.employee.Employee;

public class FindMinNMaxSalary {
    public static void main(String[] args) {

        Optional<Employee> maxSalaryEmp = EmpData.employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));

        maxSalaryEmp.ifPresent((emp) -> {
            System.out.println(emp);
        });

        Optional<Employee> minSalaryEmp = EmpData.employees.stream()
                .min(Comparator.comparingDouble(
                        Employee::getSalary));

        minSalaryEmp.ifPresent((emp) -> {
            System.out.println(emp);
        });
    }
}
