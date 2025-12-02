package com.codegnan.AssignmentDay9;

import java.util.Scanner;

public class WeatherApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int weather = sc.nextInt();
		int temperature = sc.nextInt();
		switch (weather) {
		case 1:
			if (temperature > 30) {
				System.out.println("Sunny");
			} else {
				System.out.println("Invalid Condition");
			}
			break;
		case 2:
			if (temperature < 20) {
				System.out.println("Rainy");
			} else {
				System.out.println("Invalid Condition");
			}
			break;
		case 3:
			if(temperature<10) {
				System.out.println("Severe Warning");
			}else {
				System.out.println("Stormy");
			}
			break;
			default:
				System.out.println("Invalid Condition");
		}
sc.close();
	}
}