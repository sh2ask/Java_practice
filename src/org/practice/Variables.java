package org.practice;

public class Variables {
	
//	int a = 100;
//	int b = 200;
//	void method() {
//		System.out.println(b);
//	}
	public static void main(String[] args) {
//		Variables v = new Variables();
//		v.method();
//		System.out.println(v.a);
//	}
	 String s13 = "Welcome To Java class @123";
	 int count =0;
	 for(int i=0;i<s13.length();i++) {
		    char ch1 = s13.charAt(i);
		    if(Character.isWhitespace(ch1) || !Character.isLetterOrDigit(ch1)) {
		    	count++;
		    	}
		 }
	 System.out.println(count);
		    
	 }
}
	 
	
	

