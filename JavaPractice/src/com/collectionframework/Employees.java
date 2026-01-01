package com.collectionframework;

public class Employees implements Comparable<Employees> {

    int eId;
    String empName;
    int empAge;
    double empSal;

    public Employees(int eId, String empName, int empAge, double empSal) {
        this.eId = eId;
        this.empName = empName;
        this.empAge = empAge;
        this.empSal = empSal;
    }

    @Override
    public int compareTo(Employees e) {
        // 🔴 PUT BREAKPOINT HERE
        return this.empName.compareTo(e.empName);
    }

    @Override
    public String toString() {
        return eId + " " + empName + " " + empAge + " " + empSal;
    }
}
