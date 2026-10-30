package Java.Interview.employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

interface ISalaryRange {
    String salaryRange(Employee employee);
}

public class SalaryRange {
    public static void main(String[] args) {

        ISalaryRange salaryRange = (Employee emp) -> {
            if (emp.getSalary() > 70000) {
                return "Above 70000";
            } else {
                return "Bellow 70000";
            }
        };

        Map<String, List<String>> map = EmpData.employees.stream()
                .collect(
                        Collectors.groupingBy(
                                salaryRange::salaryRange,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.toList())));

        System.out.println(map);
    }
}
