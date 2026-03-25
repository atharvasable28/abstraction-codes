package abstraction;

import java.util.Scanner;

public class Mainmenu {
       public static void main(String[] args) {
    	   Scanner sc=new Scanner(System.in);
		Payment p=null;
		
		System.out.println("Amount to pay 2 LAKH:");
		System.out.println("Payment mode");
		System.out.println("1:COD");
		System.out.println("2:UPI");
		System.out.println("3:creaditcard");
		int ch=sc.nextInt();
		switch(ch) {
		case 1-> p=new COD();
		case 2-> p=new UPIpayment();
		case 3-> p=new CreditCard();
		}
		
		System.out.println("enter amount :");
		int amt=sc.nextInt();
		
		
		p.Pay(amt);
		
		
		
	}
}
