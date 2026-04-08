package com.view;
import java.util.Scanner;
import com.controller.BankingController;
public class BankingManagementSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankingController controller = new BankingController();
		
		while(true) {
			System.out.println("**********************************************************");
			System.out.println("**********************************************************");
			System.out.println("*********** Welcome to BANKING MANAGEMENT SYSTEM *********");
			System.out.println("**********************************************************");
			System.out.println("**********************************************************");
			System.out.println("*********************1. Create Customer ******************");
			System.out.println("*********************2. Create Account *******************");
			System.out.println("*********************3. Deposit Amount *******************");
			System.out.println("*********************4. Withdraw Amount ******************");
			System.out.println("*********************5. Check Balance ********************");
			System.out.println("*********************6. View All Accounts ****************");
			System.out.println("*********************     7. EXIT      *******************");
			System.out.println("**********************************************************");
			System.out.println("**********************************************************");
			
			int choice = sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter customer id:");
				int id = sc.nextInt();
				System.out.println("Enter customer name:");
				String name = sc.next();
				controller.createCustomer(id, name);
				break;
			case 2:
				System.out.println("Enter Account type:");
				String acc_type = sc.next();
				System.out.println("Enter Account number:");
				String acc_number = sc.next();
				System.out.println("Enter Customer id:");
				int cus_id = sc.nextInt();
				System.out.println("Enter initial balance:");
				double balance = sc.nextDouble();
				controller.createAccount(acc_type, acc_number, cus_id, balance);
				break;
			case 3:
				System.out.println("Enter account number:");
				String dep_acc_number = sc.next();
				System.out.println("Enter amount:");
				double dep_amount = sc.nextDouble();
				controller.deposit(dep_acc_number, dep_amount);
				break;
			case 4:
				System.out.println("Enter account number:");
				String wd_acc_number = sc.next();
				System.out.println("Enter amount:");
				double wd_amount = sc.nextDouble();
				controller.withdraw(wd_acc_number, wd_amount);
				
				break;
			case 5:
				System.out.println("Enter account number:");
				String chk_acc_number = sc.next();
				controller.checkBalance(chk_acc_number);
				
				break;
			case 6:
				
				controller.viewAccounts();
				
				break;
			case 7:
				System.exit(0);
				break;
			default:
				System.out.println("...........Invalid Choice...........");
			}
		}
	}
}