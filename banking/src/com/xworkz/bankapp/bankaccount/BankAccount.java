package com.xworkz.bankapp.bankaccount;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Parent/Super/Base
@Getter
@Setter
@NoArgsConstructor
public class BankAccount {


    private double balance;

    public double getBalance() {
        return balance;
    }


   public void debit(double amount){

        balance=balance-amount;
   }

   public void credit(double amount){

        balance=balance+amount;
   }


 public void  transfer(BankAccount beneficiaryAccount,double amount){
        this.debit(amount);
        beneficiaryAccount.credit(amount);
   }
}
