package com.collectionframework;
import java.util.*;

public class BankApp {
    public static void main(String[] args) {

        List<Account> accounts = new ArrayList<>();

        accounts.add(new Account(1003, "Rahul"));
        accounts.add(new Account(1014, "Amit"));
        accounts.add(new Account(1002, "Neha"));
        accounts.add(new Account(1023, "Valli"));
        accounts.add(new Account(1007, "Ishu"));
        accounts.add(new Account(1009, "Nani"));

        
        
        // 🔴 Sorting happens here 🔴
        Collections.sort(accounts);
//        Collections.sort(accounts, (a1, a2) -> a1.holderName.compareTo(a2.holderName));

        for (Account a : accounts) {
            System.out.println(a.accountNo + " " + a.holderName);
        }
    }
}

