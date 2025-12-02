package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class TaxCalculator {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int i=sc.nextInt();
		double total;
		switch(r) {
		case 1:
			total=i*0.05;
			System.out.println(total);
			break;
		case 2:
			total=i*0.06;
				System.out.println(total);
			break;
		case 3:
			total=i*0.07;
				System.out.println(total);
			break;
		case 4:
			total=i*0.08;
				System.out.println(total);
			break;
			default:
				System.out.println("Invalid Region");
		}
			sc.close();
	}
}