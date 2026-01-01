package com.oops.abstraction;

public class HomeLoan extends BankLoan{

	    void getHomeLoanDocInfo() {
	        System.out.println("Your Home Loan document is verified successfully!");
	    }

	    @Override
	    public double getLoanROI() {
	        return 9.0;
	    }

	    public static void main(String[] args) {
	        System.out.println("🏠 Welcome to Home Loan Banking");
	        HomeLoan hl = new HomeLoan();

	        double empSalary = hl.getEmpSal();
	        int empCibil = hl.getEmpCibilScore();
	        int empAge = hl.getEmpAge();

	        if (empSalary >= 600000.00 && empCibil >= 700 && empAge >= 21) {
	            System.out.println("✅ Congratulations! Your Home Loan got Approved.");
	            System.out.println("Loan ROI: " + hl.getLoanROI());
	            String address = hl.getEmpAddDetails();
	            System.out.println("Address Info: " + address);
	            hl.getHomeLoanDocInfo();
	        } else {
	            System.out.println("❌ Sorry! Your Home Loan application got Rejected.");
	        }
	    }
	}


