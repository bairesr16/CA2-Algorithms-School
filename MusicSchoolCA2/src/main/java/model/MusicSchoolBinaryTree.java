/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author sara_
 */
public class MusicSchoolBinaryTree {
    private TreeNode root;

    public MusicSchoolBinaryTree() {
        this.root = null;
    }

  public void buildLevelOrder(List<Employee> employees) {
        this.root = null;
        if (employees == null || employees.isEmpty()) {
            return;
        }
        for (Employee emp : employees) {
            insertLevelOrder(emp);
        }
    }

    public void insertLevelOrder(Employee employee) {
        if (employee == null) {
            return;
        }

        TreeNode newNode = new TreeNode(employee);
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            } else {
                queue.add(current.getLeft());
            }

            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            } else {
                queue.add(current.getRight());
            }
        }
    }

    public List<String> getLevelOrderTraversal() {
        List<String> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            result.add(formatNode(current.getEmployee()));

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }

        return result;
    }

    public int getNodeCount() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodesRecursive(node.getLeft()) + countNodesRecursive(node.getRight());
    }

    public int getHeight() {
        return calculateHeightRecursive(root);
    }

    private int calculateHeightRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = calculateHeightRecursive(node.getLeft());
        int rightHeight = calculateHeightRecursive(node.getRight());
        return 1 + Math.max(leftHeight, rightHeight);
    }

    private String formatNode(Employee emp) {
        return emp.getFullName()
                + " | Manager: " + emp.getManagerType()
                + " | Department: " + emp.getDepartment();
    }

    public boolean isEmpty() {
        return root == null;
    }
}