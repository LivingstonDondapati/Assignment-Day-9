package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class LibraryFineCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		//System.out.println("Enter the code:");
		int c = s.nextInt();
		//System.out.println("Enter the days:");
		int d = s.nextInt();
		double fine = 0;
		switch (c) {
		case 1:
			if (d >= 1 && d <= 5) {
				fine = 1 * d;
				System.out.println("fine");
			} else {
				System.out.println("Invalid code");
			}
			break;
		case 2:
			if (d >= 6 && d <= 10) {
				fine = 2 * d;
				System.out.println(fine);
			} else {
				System.out.println("Invalid code");
			}
			break;
		case 3:
			if (d > 10) {
				fine = 5 * d;
				System.out.println(fine);
			} else {
				System.out.println("Invalid code");
			}
			break;
		}
		s.close();
	}

}