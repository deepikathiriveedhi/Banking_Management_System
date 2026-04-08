package com.controller;
import java.util.Collection;
import java.util.LinkedHashMap; 
import java.util.Map;
import com.model.Account;
import com.model.CurrentAccount;
import com.model.Customer;
import com.model.SavingsAccount;
public class BankingController {
	private Map<String, Account> accounts = new LinkedHashMap<String, Account>();
	private Map<Integer, Customer> customers = new LinkedHashMap<Integer, Customer>();
	public void createCustomer(int id, String name) {
		if(customers.containsKey(id)) {
			System.out.println("Customer id already exist......");
		}else {
			Customer customer = new Customer(id, name);
			customers.put(id, customer);
			System.out.println("Customer created successfully......");
		}	
	}
	public void createAccount(String acc_type, String acc_number, int cus_id, double balance) {
		if(customers.containsKey(cus_id)) {
			if(accounts.containsKey(acc_number)) {
				System.out.println("Account number already exist");
			}else {
				if(acc_type.equalsIgnoreCase("Savings")) {
					Customer customer = customers.get(cus_id);
					Account account = new SavingsAccount(acc_number, customer, balance);
					accounts.put(acc_number, account);
					System.out.println("Savings Account created successfully.....");
				}else if(acc_type.equalsIgnoreCase("Current")) {
					Customer customer = customers.get(cus_id);
					Account account = new CurrentAccount(acc_number, customer, balance);
					accounts.put(acc_number, account);
					System.out.println("Current Account created successfully.....");
				}else {
					System.out.println("Invalid account type....");
				}
			}
		}else {
			System.out.println("Customer not exist......");
		}	
	}
	public void deposit(String dep_acc_number, double dep_amount) {
		if(accounts.containsKey(dep_acc_number)) {
			Account account = accounts.get(dep_acc_number);
			account.deposit(dep_amount);
			
		}else {
			System.out.println("Invalid account number");
		}
	}
	public void withdraw(String wd_acc_number, double wd_amount) {
		if(accounts.containsKey(wd_acc_number)) {
			Account account = accounts.get(wd_acc_number);
			account.withdraw(wd_amount);
			
		}else {
			System.out.println("Invalid account number");
		}
		
	}
	public void checkBalance(String chk_acc_number) {
		if(accounts.containsKey(chk_acc_number)) {
			Account account = accounts.get(chk_acc_number);
			System.out.println("Available Balance"+account.getBalance());
		}else {
			System.out.println("Invalid account number");
		}
	}
	public void viewAccounts() {
		Collection<Account>viewacc = accounts.values();
		for(Account obj : viewacc) {
			System.out.println(obj);
			
		}
		
	}	

}