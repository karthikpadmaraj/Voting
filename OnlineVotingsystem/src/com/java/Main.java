package com.java;
import java.util.*;
public class Main {
	public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	int a;
	Votingsystem system = new Votingsystem();
	do {
		System.out.println("1.Register");
		System.out.println("2.Login");
		System.out.println("3.Vote");
		System.out.println("4.Result");
		System.out.println("5.Exit");
		System.out.println("Enter any one Option");
		 a=sc.nextInt();
		 switch(a) {
		 case 1:
		 System.out.println("Username");
		 String username=sc.next();
		 System.out.println("Password");
		 String password=sc.next();
		 system.register(username,password);
		 break;
		 case 2:

			    System.out.print("Enter Username: ");
			    String loginUser = sc.next();
			    System.out.print("Enter Password: ");
			    String loginPass = sc.next();
			    system.login(loginUser, loginPass);
			    break;	    
		 case 3:
			    System.out.print("Enter Username: ");
			    String voter = sc.next();
			    system.displayCandidates();
			    System.out.print("Enter Candidate Name: ");
			    String candidate = sc.next();
			    system.vote(voter, candidate);
			    break;	    
		 case 4:
			    system.result();
			    break;
		 case 5:

             System.out.println("Thank You");

             break;

         default:

             System.out.println("Module not completed yet.");
     }
		
	}while(a!=5);

}
}