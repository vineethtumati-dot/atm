package javaee;
import java.util.Scanner;

public class atmmm {
	
	int Balance =1000;
	void details() {
		String name ="vineeth";
		System.out.println("name: "+name);
	}
	

	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		atmmm a=new atmmm();

		System.out.println("Welcome to ATM");
		
		System.out.println("Please enter cardNumber");
		long cardNumber =sc.nextLong();
		
		 if ( cardNumber==12345678) {
			System.out.println("Enter pin");
			int pin =sc.nextInt();
			System.out.println("----Details----");
			a.details();
			System.out.println("Option");
			
	
			System.out.println("1.BalanceEnquiry");
			System.out.println("2.Withdraw");
			System.out.println("3.Deposit");
			System.out.println("4.Exit");
			
			System.out.println("Select option");
			int option =sc.nextInt();
			
			switch(option){
			
			case 1:
				
				System.out.println("BalanceEnquiry");
			break;
				
			case 2:
			System.out.println("Withdraw");
				break;
		
			case 3: 
				System.out.println("Deposit");	
				break;
			case 4:
				System.out.println("Exit");
				default:
					System.out.println("invalid option");
			}
		}
		 
		else {
			System.out.println("invalid details");
		}
		
		
		
	}


	
		
	}

	
	
