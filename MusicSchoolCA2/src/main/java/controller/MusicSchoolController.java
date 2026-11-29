/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import model.BinarySearcher;
import model.Employee;
import model.EmployeeFileManager;
import model.MenuOption;
import model.MergeSorter;
import model.MusicSchoolBinaryTree;
import view.ConsoleView;

/**
 *
 * @author sara_
 */
public class MusicSchoolController {
    private final String filePath;
    private final ConsoleView view;
    private List<Employee> employees;
    private List<Employee> sortedEmployees;
    private final List<Employee> newlyAddedEmployees;
    private final MusicSchoolBinaryTree hierarchyTree;

    public MusicSchoolController(String filePath) {
        this.filePath = filePath;
        this.view = new ConsoleView();
        this.employees = new ArrayList<>();
        this.sortedEmployees = new ArrayList<>();
        this.newlyAddedEmployees = new ArrayList<>();
        this.hierarchyTree = new MusicSchoolBinaryTree();
    }

    public void start() {
        employees = EmployeeFileManager.loadEmployees(filePath);
        view.showMessage("Loaded " + employees.size() + " records from " + filePath);

        boolean running = true;
        while (running) {
            view.displayMenu();
            int rawChoice = view.readInt("");
            MenuOption option = MenuOption.fromNumber(rawChoice);

            if (option == null) {
                view.showMessage("Invalid option. Please choose between 1 and " + MenuOption.values().length + ".");
                continue;
            }

            switch (option) {
                case SORT:
                    handleSort();
                    break;
                case SEARCH:
                    handleSearch();
                    break;
                case ADD_RECORDS:
                    handleAddRecord();
                    break;
                case CREATE_BINARY_TREE:
                    handleBinaryTree();
                    break;
                case EXIT:
                    running = false;
                    view.showMessage("Exiting Music School Management System. Goodbye!");
                    break;
            }
        }

        view.close();
    }

    private void handleSort() {
        if (employees.isEmpty()) {
            view.showMessage("No records available to sort.");
            return;
        }
        sortedEmployees = MergeSorter.sortByFullName(employees);
        view.displayEmployees(sortedEmployees, "Sorted Staff / Applicants (Recursive Merge Sort)");
    }

    private void handleSearch() {
        if (employees.isEmpty()) {
            view.showMessage("No records available to search.");
            return;
        }

        if (sortedEmployees.size() != employees.size()) {
            sortedEmployees = MergeSorter.sortByFullName(employees);
            view.showMessage("List automatically sorted by full name before binary search.");
        }

        String targetName = view.readNonEmptyString("Enter full name to search: ");
        int index = BinarySearcher.searchByFullName(sortedEmployees, targetName);

        if (index >= 0) {
            Employee found = sortedEmployees.get(index);
            view.showMessage("Match found at sorted index " + index + ": " + found);
        } else {
            view.showMessage("No staff or applicant found with full name: '" + targetName + "'");
        }
    }

    private void handleAddRecord() {
        Employee newEmp = view.promptNewEmployee();
        employees.add(newEmp);
        newlyAddedEmployees.add(newEmp);
        sortedEmployees.clear();

        boolean saved = EmployeeFileManager.appendEmployee(filePath, newEmp);
        if (saved) {
            view.showMessage("New record added and saved to " + filePath);
        } else {
            view.showMessage("Record added in memory, but failed to write to " + filePath);
        }
        
        view.displayNewlyAddedEmployees(newlyAddedEmployees);
    }

    private void handleBinaryTree() {
        if (employees.isEmpty()) {
            view.showMessage("No records available to build the hierarchy tree.");
            return;
        }
       if (employees.size() < 20) {
            view.showMessage("Warning: fewer than 20 records available (" + employees.size() + ").");
        }

        hierarchyTree.buildLevelOrder(employees);
        List<String> levelOrder = hierarchyTree.getLevelOrderTraversal();
        int height = hierarchyTree.getHeight();
        int totalNodes = hierarchyTree.getNodeCount();

        view.displayTreeSummary(levelOrder, height, totalNodes);
    }
}