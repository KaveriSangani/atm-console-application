package com.collectionframework;
class Account implements Comparable<Account> {

    long accountNo;
    String holderName;

    Account(long accNo, String holderName) {
        this.accountNo = accNo;
        this.holderName = holderName;
    }

    @Override
    public int compareTo(Account a) {
        // sorting rule: by account number
//        return Long.compare(this.accountNo, a.accountNo);
        
//        return this.accountNo.compareTo(a.accountNo); //if long is wrapper class then no need to type cast
    	return ((Long)this.accountNo).compareTo(a.accountNo);
//    	return this.accountNo < a.accountNo ? -1 : this.accountNo > a.accountNo ? 1 : 0;
    }
}