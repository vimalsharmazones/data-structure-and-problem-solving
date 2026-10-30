package Java.Interview.employee.noCollect;

import Java.Interview.employee.EmpData;

public class FindEmpBySalary {
    public static void main(String[] args) {
        EmpData.employees.stream()
                .filter((employee) -> {
                    return employee.getSalary() > 70000;
                }).toList();
    }
}
