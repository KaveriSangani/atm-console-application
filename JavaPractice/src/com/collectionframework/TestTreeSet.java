package com.collectionframework;

import java.util.TreeSet;

public class TestTreeSet {
    public static void main(String[] args) {

        TreeSet<Employees> set = new TreeSet<>();

        set.add(new Employees(101, "Rahul", 25, 50000));
        set.add(new Employees(102, "Amit", 30, 60000));
        set.add(new Employees(103, "Neha", 28, 55000));
        set.add(new Employees(104, "Rahul", 35, 80000)); // duplicate name

        System.out.println(set);
    }
}
