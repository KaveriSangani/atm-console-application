package com.collectionframework;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class RemoveAddDisplay {

    public static void main(String[] args) {

        // Step 1: Store elements in ArrayList
        List<Integer> list = new ArrayList<>(Arrays.asList(12, 23, 34, 12, 56, 34, 34));
        System.out.println("Original List: " + list);

        // Step 2: Remove duplicates (WITHOUT HashSet – manual way)
        List<Integer> uniqueList = new ArrayList<>();
        for (Integer num : list) {
            if (!uniqueList.contains(num)) {
                uniqueList.add(num);
            }
        }
        System.out.println("After removing duplicates: " + uniqueList);

        // Step 3: Add new element at index 2
        uniqueList.add(2, 14);
        System.out.println("After adding element at index 2: " + uniqueList);

        // Step 4: Display list in reverse using Stack
        Stack<Integer> stack = new Stack<>();
        for (Integer num : uniqueList) {
            stack.push(num);
        }

        System.out.print("Reversed List using Stack: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }
}

