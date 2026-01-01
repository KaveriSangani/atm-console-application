package com.oops.abstraction;

public class PersonalLoan extends BankLoan{
	void getPersonalLoanDocInfo() {
        System.out.println("Your Personal Loan document is verified successfully!");
    }

    @Override
    public double getLoanROI() {
        return 9.5;
    }

    public static void main(String[] args) {
        System.out.println("💼 Welcome to Personal Loan Banking");
        PersonalLoan pl = new PersonalLoan();

        double empSalary = pl.getEmpSal();
        int empCibil = pl.getEmpCibilScore();
        int empAge = pl.getEmpAge();

        if (empSalary >= 600000.00 && empCibil >= 700 && empAge >= 21) {
            System.out.println("✅ Congratulations! Your Personal Loan got Approved.");
            System.out.println("Loan ROI: " + pl.getLoanROI());
            String address = pl.getEmpAddDetails();
            System.out.println("Address Info: " + address);
            pl.getPersonalLoanDocInfo();
        } else {
            System.out.println("❌ Sorry! Your Personal Loan application got Rejected.");
        }
    }
}
	
