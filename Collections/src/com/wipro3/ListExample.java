package com.wipro3;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

// Employee class
class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // toString method for printing employee data
    @Override
    public String toString() {
        return "Employee[Id: " + id + ", Name: " + name + ", Salary: " + salary + "]";
    }
}

// Main class
public class ListExample {

    private static List<Employee> list = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add \n2. Delete \n3. Search \n4. View All \n5. Add Employee at Position \n6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> deleteEmployee();
                case 3 -> searchEmployee();
                case 4 -> viewAll();
                case 5 -> addEmployeeAtPosition();
                case 6 -> exit();
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void addEmployee() {
        System.out.println("Enter ID, Name, Salary:");
        int id = sc.nextInt();
        String name = sc.next();
        double salary = sc.nextDouble();
        list.add(new Employee(id, name, salary));
        System.out.println("Employee added successfully.");
    }

    static void deleteEmployee() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        boolean found = false;
        for (Employee emp : list) {
            if (emp.getId() == id) {
                list.remove(emp);
                System.out.println("Employee with ID " + id + " removed.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    static void searchEmployee() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        boolean found = false;
        for (Employee emp : list) {
            if (emp.getId() == id) {
                System.out.println("Employee found: " + emp);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    static void viewAll() {
        System.out.println("\nEmployee List:");
        if (list.isEmpty()) {
            System.out.println("No employee records available.");
        } else {
            for (Employee e : list) {
                System.out.println(e);
            }
        }
    }

    static void addEmployeeAtPosition() {
        System.out.print("Enter the position (0 to " + list.size() + "): ");
        int position = sc.nextInt();
        if (position >= 0 && position <= list.size()) {
            System.out.println("Enter ID, Name, Salary:");
            int id = sc.nextInt();
            String name = sc.next();
            double salary = sc.nextDouble();
            list.add(position, new Employee(id, name, salary));
            System.out.println("Employee added at position " + position + ".");
        } else {
            System.out.println("Invalid position.");
        }
    }

    static void exit() {
        System.out.println("Exiting...");
        System.exit(0);
    }
}
