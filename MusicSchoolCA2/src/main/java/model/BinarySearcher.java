/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.List;

/**
 *
 * @author sara_
 */
public class BinarySearcher {
    
public static int searchByFullName(List<Employee> sortedEmployees, String targetFullName) {
        if (sortedEmployees == null || sortedEmployees.isEmpty() || targetFullName == null) {
            return -1;
        }
        String cleanedTarget = targetFullName.trim().toLowerCase();
        return searchRecursive(sortedEmployees, cleanedTarget, 0, sortedEmployees.size() - 1);
    }

    private static int searchRecursive(List<Employee> list, String target, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;
        String midName = list.get(mid).getFullName().trim().toLowerCase();

        int comparison = target.compareTo(midName);

        if (comparison == 0) {
            return mid;
        } else if (comparison < 0) {
            return searchRecursive(list, target, low, mid - 1);
        } else {
            return searchRecursive(list, target, mid + 1, high);
        }
    }
}
