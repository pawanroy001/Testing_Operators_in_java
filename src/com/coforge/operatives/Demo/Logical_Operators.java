package com.coforge.operatives.Demo;

public class Logical_Operators {
	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		int c = 20;
		int d = 0;
		
		System.out.println("var1 = "+ a);
		System.out.println("var1 = "+ b);
		System.out.println("var1 = "+ c);
		
		if((a<b) && (b == c)) {
			d = a+ b+ c;
			System.out.println("The sum is :"+ d);
		}else {
			System.out.println("False Conditions");
		}
		
	}

}
