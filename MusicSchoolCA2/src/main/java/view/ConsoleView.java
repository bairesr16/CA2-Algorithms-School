/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.List;
import java.util.Scanner;
import model.Department;
import model.Employee;
import model.ManagerType;
import model.MenuOption;

/**
 *
 * @author sara_
 */
public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void displayMenu() {
        System.out.println("\n=== MUSIC SCHOOL MANAGEMENT SYSTEM ===");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getNumber() + ". " + option.getLabel());
        }
        System.out.print("Select an option (1-" + MenuOption.values().length + "): ");
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g. 42000).");
            }
        }
    }

    public String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    public String selectDepartment() {
        System.out.println("Available Departments:");
        Department[] departments = Department.values();
        for (int i = 0; i < departments.length; i++) {
            System.out.println("  " + (i + 1) + ". " + departments[i].getDisplayName());
        }
        while (true) {
            int choice = readInt("Choose department number: ");
            if (choice >= 1 && choice <= departments.length) {
                return departments[choice - 1].getDisplayName();
            }
            System.out.println("Invalid department selection. Try again.");
        }
    }

    public String selectManagerType() {
        System.out.println("Available Manager Types:");
        ManagerType[] types = ManagerType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println("  " + (i + 1) + ". " + types[i].getDisplayName());
        }
        while (true) {
            int choice = readInt("Choose manager type number: ");
            if (choice >= 1 && choice <= types.length) {
                return types[choice - 1].getDisplayName();
            }
            System.out.println("Invalid manager type selection. Try again.");
        }
    }

    public Employee promptNewEmployee() {
        System.out.println("\n--- Add New Music School Staff / Applicant ---");
        String firstName = readNonEmptyString("First Name: ");
        String lastName = readNonEmptyString("Last Name: ");
        String gender = readNonEmptyString("Gender: ");
        String email = readNonEmptyString("Email: ");
        double salary = readDouble("Salary: ");
        String department = selectDepartment();
        String position = readNonEmptyString("Position: ");
        String jobTitle = readNonEmptyString("Job Title: ");
        String company = readNonEmptyString("Company / School Name: ");
        String managerType = selectManagerType();

        return new Employee(
                firstName, lastName, gender, salary,
                department, email, position, jobTitle, company, managerType
        );
    }

    public void displayEmployees(List<Employee> employees, String header) {
        System.out.println("\n--- " + header + " (" + employees.size() + ") ---");
        if (employees.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i));
        }
    }

    public void displayTraversal(String title, List<String> nodes) {
        System.out.println("\n--- " + title + " ---");
        if (nodes.isEmpty()) {
            System.out.println("Hierarchy tree is empty.");
            return;
        }
        for (String node : nodes) {
            System.out.println("  • " + node);
        }
    }

    public void close() {
        scanner.close();
    }
    public void displayNewlyAddedEmployees(List<Employee> newlyAdded) {
        System.out.println("\n--- Newly Added Records (" + newlyAdded.size() + ") ---");
        if (newlyAdded.isEmpty()) {
            System.out.println("No new records added yet.");
            return;
        }
        for (int i = 0; i < newlyAdded.size(); i++) {
            System.out.println((i + 1) + ". " + newlyAdded.get(i));
        }
    }

    public void displayTreeSummary(List<String> levelOrderNodes, int height, int totalNodes) {
        System.out.println("\n--- Music School Binary Tree (Level-Order) ---");
        System.out.println("Total Nodes: " + totalNodes);
        System.out.println("Tree Height: " + height);
        if (levelOrderNodes.isEmpty()) {
            System.out.println("Hierarchy tree is empty.");
            return;
        }
        for (int i = 0; i < levelOrderNodes.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + levelOrderNodes.get(i));
        }
    }
}
