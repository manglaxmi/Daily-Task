package com.reverseEachWord;

public class ReverseEachword {
	
	public static void main(String[] args) {
		
		String s="Java Program Language";
		
		String rev="";
		
		String[] str=s.split(rev);
		
		for(int i=s.length()-1;i>=0;i-- ) {
			
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
	}

}
