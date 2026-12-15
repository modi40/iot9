package exam;

import org.springframework.context.annotation.*;
import java.util.*;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', dept='" + department + "', salary=" + salary + "}";
    }
}

class HRService {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) return e;
        }
        return null;
    }
}

@Configuration
class AppConfig {
    @Bean
    public HRService hrService() {
        return new HRService();
    }
}

public class HRApplication {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
            new AnnotationConfigApplicationContext(AppConfig.class);

        HRService hr = context.getBean(HRService.class);
        hr.addEmployee(new Employee(101, "Aarav Sharma", "Engineering", 65000));
        hr.addEmployee(new Employee(102, "Priya Patel", "Human Resources", 52000));
        hr.addEmployee(new Employee(103, "Rohan Deshmukh", "Finance", 58000));

        System.out.println("=== All Employees ===");
        for (Employee e : hr.getAllEmployees()) {
            System.out.println(e);
        }

        System.out.println("Search ID 102: " + hr.findById(102));
        context.close();
    }
}
