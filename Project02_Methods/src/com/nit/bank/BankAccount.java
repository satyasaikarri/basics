package com.nit.bank;

public class BankAccount {

	private static String branch = "SBI";
	private double balance = 20000;
	private long accountNumber = 123456789l;
	private String accountHolderName = "Satya sai Karri";

	public double withdraw(double amount) {
		balance=balance-amount;
		return balance ;
	}

	public double deposit(double amount) {
				 balance =balance+ amount;
				return balance;
	}

	public double displayBalance() {
		return balance;
	}

	public void display() {
		System.out.println("Account Holder name\t:" + accountHolderName);
		System.out.println("Account accountNumber \t:" + accountNumber);
		System.out.println("Account branch \t:" + branch);
		System.out.println("Account Intial Balance \t:" + balance);

	}

	public static void main(String[] args) {
		BankAccount acc1 = new BankAccount();
		System.out.println("============Account One Holder Details============");
		acc1.display();

		System.out.println("Account one Holder deposit some amount on bankAccount1");
		acc1.deposit(20000);
		System.out.println(acc1.displayBalance());
		System.out.println("Account one Holder withdraw some amount on bankAccount1");
		acc1.withdraw(10000);
		System.out.println(acc1.displayBalance());
		
		acc1.display();
	

	}

}
