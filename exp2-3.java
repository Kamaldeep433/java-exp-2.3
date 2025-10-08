import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + salary;
    }
}

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + price;
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("=== PART A: Sorting Employees ===");
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(103, "Karan", 55000));
        employees.add(new Employee(101, "Asha", 75000));
        employees.add(new Employee(102, "Rahul", 65000));

        System.out.println("Before Sorting:");
        employees.forEach(System.out::println);

        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        employees.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
        System.out.println("\nSorted by Salary:");
        employees.forEach(System.out::println);

        System.out.println("\n\n=== PART B: Filtering and Sorting Students ===");
        List<Student> students = Arrays.asList(
            new Student(1, "Amit", 88.5),
            new Student(2, "Neha", 65.0),
            new Student(3, "Ravi", 92.0),
            new Student(4, "Kiran", 72.3)
        );

        System.out.println("Students with marks > 70 (sorted by marks):");
        students.stream()
                .filter(s -> s.marks > 70)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .forEach(System.out::println);

        System.out.println("\n\n=== PART C: Stream Operations on Product Dataset ===");
        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 85000),
            new Product(2, "Mouse", 800),
            new Product(3, "Keyboard", 1500),
            new Product(4, "Monitor", 12000),
            new Product(5, "Phone", 40000)
        );

        System.out.println("Products priced above 10,000:");
        products.stream()
                .filter(p -> p.price > 10000)
                .forEach(System.out::println);

        System.out.println("\nProducts sorted by price:");
        products.stream()
                .sorted(Comparator.comparingDouble(p -> p.price))
                .forEach(System.out::println);

        double avgPrice = products.stream()
                                  .mapToDouble(p -> p.price)
                                  .average()
                                  .orElse(0.0);
        System.out.println("\nAverage Price: " + avgPrice);

        long count = products.stream()
                             .filter(p -> p.price < 5000)
                             .count();
        System.out.println("Products priced below 5000: " + count);
    }
}
