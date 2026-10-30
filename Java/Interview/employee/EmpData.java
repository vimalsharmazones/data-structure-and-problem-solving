package Java.Interview.employee;

import java.util.List;
import java.util.Map;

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

/*
 * 1.
 * 2. Emp by Dept by Age
 * 3. Filter Emp by Salary in Dept
 * 4. Find Emp Dept-wise Whose Salary Is Greater Than 75000
 *
 * 5. Find the nth-Highest Salary in Each Department
 * 
 * 6. Group Employees by Gender and Calculate Average Salary
 * 7. Find the Highest-Paid Employee in Each Department
 * - Employee Object
 * - Employee Name
 * 8. Find Departments Where the Average Salary Exceeds ₹75,000
 * 9. Find the Top Two Highest-Paid Employees in Each Department
 * 10. Find the Youngest Employee in Each Department
 * 
 * 11. Find the Highest-Paid Male Employee in Each Department (equals METHOD)
 * 12. Find Employees Earning More Than Their Department's Average Salary
 * - Group in Dept
 * - Give only single List
 * 13. Find the Department with the Second-Highest Average Salary
 * 14. Find Departments(names) with at Least Two Employees Earning More Than
 * ₹80,000
 * - as List
 * - as Array
 * - as Map
 * 15. Find the Highest-Paid Employee by Gender in Each Department
 * 16. Find the Top Two Departments by Average Salary
 * 17. Find Employees Whose Salaries Are Above Both Their Department's Average
 * and the Overall Average
 */
/*
 * 1. Find the Department with the Highest Total Salary Expense: Group employees
 * by department, calculate the sum of salaries in each department, and return
 * the department with the highest total salary expense.
 * 
 * 2. Find the Gender Distribution in Each Department: Group employees by
 * department and calculate the percentage of male and female employees in each
 * department. Return a nested map containing the percentages.
 * 
 * Find Employees Whose Salary Is Greater Than the Average Salary of Employees
 * of the Same Gender: Calculate the average salary for each gender and return
 * employees earning more than their respective gender's average salary.
 * 
 * Find the Department with the Highest Salary-to-Age Ratio: For each
 * department, calculate the average of each employee's salary divided by their
 * age. Return the department with the highest average ratio.
 * 
 * Find the Second-Youngest Employee in Each Gender Group: Group employees by
 * gender and find the second-youngest employee in each group, considering
 * distinct ages.
 * 
 * Partition Employees into Two Groups Based on Salary: Use a single Stream
 * collection operation to partition employees into two lists: those earning
 * more than ₹75,000 and those earning ₹75,000 or less. Return a Map<Boolean,
 * List<Employee>>.
 * 
 * Find the Department with the Greatest Salary Range: For each department,
 * calculate the difference between the highest and lowest salaries. Return the
 * department with the greatest salary range.
 * 
 * Find Employees Who Share the Same Salary: Identify salary values shared by
 * two or more employees and return a Map<Integer, List<Employee>> containing
 * only those salary groups.
 * 
 * Find the Median Salary of All Employees: Calculate the median salary across
 * all employees. Handle both even and odd numbers of employees correctly,
 * without modifying the original list.
 * 
 * Generate a Department-Wise Salary Summary: For each department, calculate the
 * employee count, total salary, average salary, minimum salary, and maximum
 * salary. Return a Map<String, ...> using an appropriate custom result type or
 * nested structure, and implement the aggregation efficiently using Java
 * Streams.
 */

/*
 * 1. Get the names of all employees in uppercase.
 * 2. Find the employees sorted by salary in ascending order & Desc
 * 3. Find the top 3 highest-paid employees.
 * 4. Find the second-highest salary among all employees.
 * 5. Count the number of employees earning more than ₹75,000.
 * 6. Calculate the total salary of all employees.
 * 7. Find the average salary of all employees.
 * 8. Check whether any employee belongs to the HR department.
 * 9. min & max salary
 * 10. Find the first employee whose salary exceeds ₹90,000.
 * 11. Find any employee who belongs to the Finance department.
 * 12. Check whether all employees are at least 24 years old.
 * 13. Check whether no employee earns less than ₹40,000.
 * 14. Find the youngest employee.
 * 15. Print the distinct departments.
 * 16. Calculate the total number of characters in all employee names.
 * 17. Convert all employee names into an array of strings.
 * 18. Sort Employees by Salary in Descending Order. If Salaries Are Equal, Sort
 * by Name in Ascending Order.
 * 19. Sort Employees by Department in Alphabetical Order, Then by Age in
 * Descending Order.
 * 20. Sort Employees by Gender, Then by Salary in Descending Order, and Finally
 * by Name in Ascending Order.
 */

// https://chatgpt.com/c/6ae1867b-4e28-83ee-8b16-b3523383a5f7

// Create Immutable Casss with List & Map
// Diamon Problem
// Singlonton Class
// Array of words to Character Stream
// String[] eadible = { "fruit:banana", "fruit:apple", "veg:Tomato" };
