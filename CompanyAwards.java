package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class CompanyAwards {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int c=sc.nextInt();
		int s=sc.nextInt();
		double n=100000;
		switch(c) {
		case 1:
			n=s*0.1;
			System.out.println(n);
		break;
		case 2:
			n=s*0.5;
				System.out.println(n);
		break;
		case 3:
			n=s+500;
			    System.out.println(n);
		break;
		default:
		System.out.println("Invalid role");
		}	
		sc.close();

	}

}