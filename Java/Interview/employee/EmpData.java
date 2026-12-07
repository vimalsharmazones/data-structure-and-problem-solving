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
 * A. Filtering, Mapping and Basic Operations
 * Concepts: filter(), map(), distinct(), count(), toList(), toArray()
 * 1. Find all employees whose salary is greater than ₹75,000.
 * - Employee objects
 * - Employee names
 * 2. Find all distinct department names. (New)
 * 3. Find employees belonging to a specific department whose salary exceeds
 * ₹75,000.
 * 4. Find the minimum and maximum salary among all employees.
 * 5. Check whether: (New)
 * - Any employee earns more than ₹1,00,000.
 * - All employees earn more than ₹30,000.
 * - No employee earns less than ₹20,000.
 * B. Sorting and Comparator
 * Concepts: sorted(), Comparator.comparing(), comparingDouble(), reversed(),
 * thenComparing()
 * 6. Sort employees by salary in descending order. If salaries are equal, sort
 * by name in ascending order.
 * 7. Sort employees by department in alphabetical order, then by age in
 * descending order.
 * 8. Sort employees by gender, then by salary in descending order, and finally
 * by name in ascending order.
 * 9. Find the nth-highest distinct salary among all employees. (New)
 * C. Basic Grouping and Partitioning
 * Concepts: groupingBy(), partitioningBy(), mapping(), counting()
 * 10. Group employees by department.
 * - Employee objects
 * - Employee names
 * - Employee count
 * 11. Group employees by department and then by age.
 * 12. Find employees department-wise whose salary is greater than ₹75,000.
 * 13. Group employees having the same salary and return only groups containing
 * multiple employees.
 * 14. Partition employees into two groups based on whether their salary exceeds
 * ₹75,000. (New)
 * D. Grouping with Aggregation
 * Concepts: averagingDouble(), summingDouble(), summarizingDouble(), minBy(),
 * maxBy()
 * 15. Group employees by gender and calculate their average salary.
 * 16. Calculate the total salary expenditure of each department.
 * 17. Generate a department-wise salary summary containing:
 * - Employee count
 * - Minimum salary
 * - Maximum salary
 * - Average salary
 * - Total salary
 * 18. Find the highest-paid employee in each department.
 * - Employee object
 * - Employee name
 * 19. Find the youngest employee in each department.
 * 20. Find the highest-paid male employee in each department using equals().
 * 21. Find the highest-paid employee by gender in each department.
 * E. Grouping with Advanced Downstream Collectors
 * Concepts: collectingAndThen(), filtering(), mapping(), limit(), skip(),
 * teeing()
 * 22. Find the top two highest-paid employees in each department.
 * 23. Find the nth-highest distinct salary in each department.
 * 24. Group employees by department and filter employees earning more than
 * ₹75,000 while retaining departments with no matching employees. (New)
 * 25. Find both the youngest and highest-paid employee in each department using
 * a single downstream collector. (New)
 * F. Filtering and Sorting Aggregated Results
 * Concepts: Map.Entry, entrySet(), comparingByValue(), toMap()
 * 26. Find departments where the average salary exceeds ₹75,000.
 * 27. Find departments having at least two employees earning more than ₹80,000.
 * - As List of department names
 * - As Array of department names
 * - As Map of department names and employee counts
 * 28. Find the department with the highest total salary expenditure.
 * 29. Find the department with the second-highest average salary.
 * 30. Find the top two departments by average salary.
 * G. Multiple Stream Operations and Calculations
 * Concepts: Multiple stream pipelines, intermediate maps, nested grouping,
 * percentage calculation.
 * 31. Find employees earning more than their respective department's average
 * salary.
 * - Grouped by department
 * - As a single list
 * 32. Find employees whose salaries are above both their department's average
 * salary and the overall average salary.
 * 33. Find the gender percentage in each department.
 * H. Remaining Important Stream Concepts
 * These additional questions cover important Stream API concepts that are
 * missing from your original list.
 * 34. Calculate the total salary of all employees using reduce(). (New)
 * 35. Convert a nested Map<String, List<Employee>> into a single list of
 * employees using flatMap(). (New)
 * 36. Convert the employee list into a map using employee ID as the key and
 * employee object as the value using toMap(). (New)
 * 37. Convert the employee list into a map using department as the key and the
 * highest-paid employee as the value, using the merge function of toMap().
 * (New)
 * 38. Generate a comma-separated string of employee names in each department
 * using joining(). (New)
 * 39. Calculate the average salary using mapToDouble() and primitive stream
 * operations. (New)
 */

// https://chatgpt.com/c/6ae1867b-4e28-83ee-8b16-b3523383a5f7

// Interesting
// https://chatgpt.com/c/6b168579-b260-83e8-8dac-60eb9b8f3c21

// Create Immutable Casss with List & Map
// Diamon Problem
// Singlonton Class
// Array of words to Character Stream
// Deep Clone
// String[] eadible = { "fruit:banana", "fruit:apple", "veg:Tomato" };

/*
 * A. OOP & Class Design
 * 1. Create an Immutable Class containing List, Map and mutable custom objects.
 * - using regular class
 * - using record
 * 2. Demonstrate and resolve the Diamond Problem using interfaces.
 * 3. Implement a Thread-Safe Singleton Class using different approaches.
 * 4. Prevent Singleton violation through Reflection, Serialization and Cloning.
 * 5. Implement Shallow Cloning and Deep Cloning.
 * 6. Implement a custom Builder Design Pattern.
 * 7. Create a class that allows a maximum of three instances.
 * 8. Demonstrate the order of execution of static blocks, instance blocks,
 * field initialization and constructors in inheritance.
 * 9. Demonstrate what happens when a parent constructor calls an overridden
 * child method.
 * 10. Demonstrate Method Overloading ambiguity when passing null as an
 * argument.
 * 11. Create an Immutable Record containing mutable objects.
 * B. Collections & Object Equality
 * 12. Override equals() and hashCode() for a custom Employee class.
 * 13. Demonstrate what happens when a mutable object is used as a HashMap key.
 * 14. Demonstrate what happens when equals() is overridden without overriding
 * hashCode().
 * 15. Implement a custom HashMap.
 * 16. Implement an LRU Cache using LinkedHashMap.
 * 17. Demonstrate how Comparator affects duplicate elements in a TreeSet.
 * 18. Reproduce and resolve ConcurrentModificationException.
 * C. JVM, Generics & Exception Handling
 * 19. Demonstrate String Pool behaviour using ==, equals() and intern().
 * 20. Demonstrate Integer Caching and unexpected behaviour using ==.
 * 21. Demonstrate PECS (Producer Extends, Consumer Super) using a generic
 * method.
 * 22. Implement a custom resource using AutoCloseable and demonstrate
 * suppressed exceptions.
 * 23. Demonstrate the behaviour when try
 * 
 */