package com.xworkz.bankapp;

import com.xworkz.bankapp.bankaccount.BankAccount;
import com.xworkz.bankapp.current.CurrentAccount;
import com.xworkz.bankapp.saving.SavingAccount;

public class BankRunner {


    public static void main(String[] args) {
// Transfer:parameter BankAccount arg:can be BankAccount of any of its child org

         SavingAccount raviAccount=new SavingAccount();
        raviAccount.credit( 20000.00);

        raviAccount.getBalance();


      /*  CurrentAccount businessAccount=new CurrentAccount();
        businessAccount.credit(10000.00);

        System.out.println("The"+businessAccount.getBalance());

        raviAccount.transfer(businessAccount,6000.00);

        BankAccount friendAccount=new BankAccount();


        raviAccount.transfer(friendAccount,1000.00);

        System.out.println("The Available  Balance is Ravi's Account: "+raviAccount.getBalance());

        System.out.println("The Available  Balance is Friend's Account: "+friendAccount.getBalance());

         BankAccount momAccount=new BankAccount();

         momAccount.transfer(raviAccount, 1000.00);
         SavingAccount savingAccount=new SavingAccount();

         raviAccount.transfer(savingAccount,1000.00);
        System.out.println("The SavingAccount balance:"+savingAccount.getBalance());





         BankAccount raviSavingAccount=new SavingAccount();
         raviAccount.transfer(raviSavingAccount,1000.00);

         BankAccount raviCurrentAccount=new CurrentAccount();
         raviAccount.transfer(raviCurrentAccount,2000.00);
        System.out.println("The CurrentAccount balance:"+raviCurrentAccount.getBalance());



        BankAccount rajuSavingAccount=new SavingAccount();

         raviAccount.transfer(rajuSavingAccount,1000.00);
        System.out.println("The SavingAccount balance:"+rajuSavingAccount.getBalance());


        BankAccount tataCurrentAccount=new CurrentAccount();

         tataCurrentAccount.transfer(raviCurrentAccount,1000.00);

         BankAccount rajeshSavingAccount=new SavingAccount();

         rajeshSavingAccount.transfer(rajeshSavingAccount,1000.00);

         BankAccount rajeshCurrentAccount=new CurrentAccount();

         rajeshCurrentAccount.transfer(rajeshCurrentAccount,3000.00);

         SavingAccount CurrentAccount=new SavingAccount();

         CurrentAccount.transfer(raviCurrentAccount,11000.00);



         SavingAccount fatherAccount=new SavingAccount();

         raviAccount.transfer(fatherAccount,2000.00);


         SavingAccount sisterAccount=new SavingAccount();
         raviAccount.transfer(sisterAccount,5000.00);

         SavingAccount brotherAccount=new SavingAccount();
         brotherAccount.credit(10000.00);
         raviAccount.transfer(brotherAccount,1000.00);

         SavingAccount friendAccount1=new SavingAccount();
         raviAccount.transfer(friendAccount1,1000.00);*/

         BankAccount SavingAccount=new SavingAccount(1000.00);
        System.out.println("The minimum balance is saving account: "+SavingAccount.getBalance());

        BankAccount CurrentAccount=new CurrentAccount(10000.00);
        System.out.println("The minimum Balance of current account: "+CurrentAccount.getBalance());




    }
}
