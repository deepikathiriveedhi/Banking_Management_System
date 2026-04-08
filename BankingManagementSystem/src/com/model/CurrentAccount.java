package com.model;

	public class CurrentAccount extends Account{
		private static final double OVER_DRAFT_LIMIT = -10000.00;
		public CurrentAccount(String account_number, Customer customer, double balance) {
			super(account_number, customer, balance);
		}
		@Override
		public void withdraw(double amount) {
			if(getBalance() - amount >= OVER_DRAFT_LIMIT) {
				System.out.println("Amount withdraw successful....");
				setBalance(getBalance() - amount);
			}else {
				System.out.println("Over draft limit exceeded....");
			}
		}	
	}


