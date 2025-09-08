package com.xworkz.bankapp.saving;

import com.xworkz.bankapp.bankaccount.BankAccount;
//child/sub/Derived/

public class SavingAccount extends BankAccount {


public SavingAccount(){
}

public SavingAccount(double minBalance){
    this.credit(minBalance);
}


}
