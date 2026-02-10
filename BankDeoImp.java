package com.jsp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public  class BankDeoImp implements Bank {
	
	private static final String password = null;
	private Connection connection;
	public String url ="jdbc:mysql://localhost:3306?user=root&password=12345";
	private String select;
	
	// Implementation of Create Account
	public void newAccount() {
		
		System.out.println("-------------");
		
		String insert = "insert into teca41.bank(name,MobileNumber,password)values(?,?,?)";
		
		Scanner sc =new Scanner(System.in);
		
		  try {
			connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(insert);
			System.out.println("Enter the name : ");
			String name = sc.next();
			System.out.println("Enter the Mobile no : ");
			String mobile = sc.next();
			while (mobile.length()!= 10) {
				System.out.println("Mobile No Should Be Exactly 10 Digits");
				System.out.println("Re-Enter Mobile no : ");
				mobile = sc.next();
				
			}
			System.out.println("Enter the Pin : ");
			String pin = sc.next();
			while (pin.length()!=4) {
				System.out.println("Pin Should Be Exactly 4 Digits");
				System.out.println("Re-Enter Pin : ");
				pin = sc.next();
				
			}
			//set the values to the placeHolder
			ps.setString(1, name);
			ps.setString(2, mobile);
			ps.setString(3, pin);
			
			int num = ps.executeUpdate();
			if (num!=0) {
			System.out.println("Registration Succefully-----------");
			}
			else {
				System.out.println("Enter Vild Details");
			}
			connection.close();
			System.out.println("_-_-_-_-_-");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	// Implementation of Credit method
	public void credit() {
		System.out.println("_-_-_-_-_-_");
		String select = " select * from teca41.bank where MobileNumber=? and password =?;";
		try {
			connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(select);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the mobile no : ");
			String mobile = sc.next();
			System.out.println("Enter the pin : ");
			String pin = sc.next();
			// set the values to the paceHolder
			ps.setString(1, mobile);
			ps.setString(2, pin);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				String update = "update teca41.bank set Amount =? where MobileNumber =? and password=?";
				System.out.println("Enter the Amount : ");
				double amo = sc.nextDouble();
				double amount = amo + rs.getDouble(4);
				PreparedStatement ps1 = connection.prepareStatement(update);
				// set the values to the placeHolder
				ps1.setDouble(1, amount);
				ps1.setString(2, mobile);
				ps1.setString(3, pin);
				int num = ps1.executeUpdate();
				if (num != 0) {
					System.out.println("Amount Deposited _____________--");
				}else {
					System.out.println("Last Transction Cancelled");
				}
			}else {
				System.out.println("Invalid Data...............");
			}
			connection.close();
			System.out.println("__________--------------");		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	// Implementation of debit method
		public void debit() {
			System.out.println("_-_-_-_-_-_");
			String select = " select * from teca41.bank where MobileNumber=? and password =?;";
			try {
				connection = DriverManager.getConnection(url);
				PreparedStatement ps = connection.prepareStatement(select);
				Scanner sc = new Scanner(System.in);
				System.out.println("Enter the mobile no : ");
				String mobile = sc.next();
				System.out.println("Enter the pin : ");
				String pin = sc.next();
				// set the values to the paceHolder
				ps.setString(1, mobile);
				ps.setString(2, pin);
				ResultSet rs = ps.executeQuery();
				if (rs.next()) {
					String update = "update teca41.bank set Amount =? where MobileNumber =? and password=?";
					System.out.println("Enter the Amount : ");
					double amo = sc.nextDouble();
					double amount = rs.getDouble(4)-amo;
					if (amo<=amount) {
						double amount1 = amount-amo;
						PreparedStatement ps1 = connection.prepareStatement(update);
						//set the values placeholder
						ps1.setDouble(1, amount);
						ps1.setString(2, mobile);
						ps1.setString(3, pin);
						int num =ps1.executeUpdate();
						if (num!=0) {
							System.out.println("amount is Deposited..........");
						} else {
							System.out.println("last transaction cancelled...........");
						}
				}
				else {
					System.out.println("Invalid Data...............");
				}
				}connection.close();
				System.out.println("__________--------------");		
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		//Implementation of balanceCheck
		public void balanceCheck() {
			System.out.println("--------------------------");
			String query = "select Amount from teca41.bank where MobileNumber =? and password=?";


		    try {
		        Connection con = DriverManager.getConnection(url);
		        
		        Scanner sc = new Scanner(System.in);

			    System.out.print("Enter mobile no: ");
			    long mobile = sc.nextLong();

			    System.out.print("Enter pin: ");
			    int pin = sc.nextInt();

		        PreparedStatement ps = con.prepareStatement(query);
		        ps.setLong(1, mobile);
		        ps.setInt(2, pin);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            double balance = rs.getDouble("Amount");
		            System.out.println("Available Balance: " + balance);
		        } else {
		            System.out.println("Invalid Account Number or PIN");
		        }

		        con.close();

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}

		
	// Implementation of changePassword Method
	public void changePassword() {
		System.out.println("---------------------");
		String select = "select * from teca41.bank where MobileNumber =? and password=?";
		try {
			connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(select);
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Mobile no : ");
			String mobile = sc.next();
			System.out.println("Enter the pin : ");
			String password = sc.next();
			// set the values placeHolder
			ps.setString(1, mobile);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				String update1 = " update teca41.bank set password =? where MobileNumber =? and password=?";
				System.out.println("Enter the Old Pin : ");
				String Pin1 = sc.next();
				String oPin = rs.getString(5);
				if (Pin1.equals(oPin)) {
					System.out.println("Enter the new Pin : ");
					String nPin1 = sc.next();
					System.out.println("Re-Enter the pin : ");
					String nPin2 = sc.next();
					if (Pin1.equals(oPin)) {
						PreparedStatement ps1 = connection.prepareStatement(update1);
						// set the values to the placeHolder
						ps1.setString(1, nPin1);
						ps1.setString(2, mobile);
						ps1.setString(3, password);
						int num = ps1.executeUpdate();
						if (num !=0) {
							System.out.println("Pin Update Successfully---------");
						}else {
							System.out.println("Last Transction Cancelled........");
						}
					}else {
						System.out.println("Pin Does Not Match..........");
					}
				}else {
					System.out.println("You Enter wrong pin........");
				}
			}else {
				System.out.println("Invaild Data..........");
			}
			connection.close();
			System.out.println("______________-------------------");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	//Implementation  of MobileTransction
	public void mobileTransaction() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your mobile number");
		String mb = sc.next();
		System.out.println("Enter your password");
		String password = sc.next();
		double sdamount;
		String smb;
		String name;
		
		
		String select = "select * from teca41.bank where MobileNumber=? and password=?";
		
		try {
			connection= DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(select);
			ps.setString(1, mb);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				sdamount= rs.getDouble(4);
				smb = rs.getString(3);
				name = rs.getString(2);
				
				System.out.println("Enter receivers mobile number");
				String rmb= sc.next();
				String select1 = "select * from teca41.bank where MobileNumber=?";
				PreparedStatement ps1 = connection.prepareStatement(select1);
				ps1.setString(1, rmb);
				ResultSet rs1 = ps1.executeQuery();
				if (rs1.next()) {
					System.out.println("Enter the amount");
					double ramount = sc.nextDouble();
					if (sdamount>=ramount) {
						double rdamount = rs1.getDouble(4);
						double add = rdamount+ramount;
						double sub = sdamount-ramount;
						String updates = "update teca41.bank set Amount=? where MobileNumber=?";
						PreparedStatement pss = connection.prepareStatement(updates);
						pss.setDouble(1, sub);
						pss.setString(2, smb);
						
						int num = pss.executeUpdate();
						if (num!=0) {
							String updater = "update teca41.bank set Amount=? where MobileNumber=?";
							PreparedStatement psr = connection.prepareStatement(updater);
							psr.setDouble(1, add);
							psr.setString(2, rmb);
							int num1 = psr.executeUpdate();
							if (num1!=0) {
								
								System.out.println("received from "+name);
								System.out.println("mobile number :");
								for (int i = 0; i < smb.length(); i++) {
									if (i>2&&i<8) {
										System.out.println("*");
									} else {
										System.out.println(smb.charAt(i));
									}
								}
								System.out.println();
								System.out.println("amount"+ramount+"/-");
							} else {
								System.out.println("404 error");
							}
						} else {
							System.out.println("invalid details");
						}
					} else {
						System.out.println("insufficient amount");
					}
				} else {
					System.out.println("No data found");
				}
			} else {
				System.out.println("Open new account");
			}connection.close();
			System.out.println("----------------------------------");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
