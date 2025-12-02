package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class HotelPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		System.out.println("enter the room");
		System.out.println("enter the season");
		int Room =s.nextInt();
		int Season =s.nextInt();
		
		switch(Room) {
		case 1:
			if (Season==1) {
				System.out.println("Standard Room(peak):$100");
		}else if (Season == 2) {
			System.out.println("Standard Room(off peak):$80");
		}else {
			System.out.println("enter invalid");
			
		}
		break;
	
		case 2:
			if(Season==1) {
				System.out.println("Deluxe Room(peak):$200");
		}else if (Season==2){
			System.out.println("Deluxe Room(off peak):$150");
		}else {
			System.out.println("invalid code");
		}
		break;	
		
		default:
	      System.out.println("Invalid input");
			
		}
			
	}

}