package com.oops.abstraction;

public abstract class BankLoan implements Loan {


    // Common implementation for address (shared by all loan types)
  
    public String getEmpAddDetails() {
        System.out.println("Enter your flat number:");
        int flat = sc.nextInt();

        System.out.println("Enter your street:");
        String street = sc.next();

        System.out.println("Enter your city:");
        String city = sc.next();

        System.out.println("Enter the pincode:");
        long pin = sc.nextLong();

        return "Flat No: " + flat + ", Street: " + street + ", City: " + city + ", Pincode: " + pin;
    }

    @Override
    public int getEmpCibilScore() {
    	 System.out.println("Enter your CIBIL score:");
         return sc.nextInt();
    }

    @Override
    public int getEmpAge() {
        System.out.println("Enter your age:");
        return sc.nextInt();
    }

    @Override
    public double getEmpSal() {
        System.out.println("Enter your salary:");
        return sc.nextDouble();
    }

    // Abstract method - subclasses must provide their own ROI
    @Override
    public abstract double getLoanROI();
}
