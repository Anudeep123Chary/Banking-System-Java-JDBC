package com.jsp.jdbc;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Bank bank = new BankDeoImp();
		boolean st = true;
		Scanner sc = new Scanner(System.in);
		while (st) {
			System.out.println("Enter \n 1 for Debit \n 2 for balance check \n 3 for mobile transaction \n 4 for credit \n 5 for new account \n 6 for change password");
			int a = sc.nextInt();
			switch (a) {
			case 1:bank.debit();
				break;
			case 2:bank.balanceCheck();
			    break;
			case 3:bank.mobileTransaction();
				break;
			case 4:bank.credit();
				break;
			case 5:bank.newAccount();
				break;
			case 6: bank.changePassword();
				break;
			default:System.out.println("Enter valid number");
			}
			System.out.println("Do you want to continue \n yes \n no");
			
			String response= sc.next();
			if (response.equalsIgnoreCase("yes")) {
				st=true;
			} else {
				st=false;
				System.out.println("thank you visit again");
			}
		}
	}
}
