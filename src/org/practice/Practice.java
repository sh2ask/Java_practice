package org.practice;


public class Practice {
	public static void main(String[] args) {
		String s1 = "Java is powerfull";
		//replace
		if(s1.contains("Java")) {
			s1 =  s1.replace("Java", "python");
			}
		System.out.println(s1);
		
		String s2 = "Learn Java";
		String x = s2.replaceAll(" ", "#");
		System.out.println(x);
		//contains
		String s3 = "342342@34324";
		boolean c1 = s3.contains("@");
		if(c1 == true) {
		System.out.println("valid");
		} else {
			System.out.println("not valid");
		}
		String s6 = "1234567877";
		
		if(s6.length()>8) {
			System.out.println("invalid");
		} else {
			System.out.println("valid");
		}
	    //to upper and lowercase 
		String s4 = "WELCOME";
		String s5 = "welcome";
		String g = s4.toLowerCase();
		System.out.println(g);
		//to display a particular character
	  //  char a = s1.charAt(3);
	   // int b = s2.lastIndexOf(a);
	    char c = s3.charAt(4);
	    //equals to compare
	    boolean a1 = s4.equals(s5);
	    boolean a2 = s4.equalsIgnoreCase(s5);
		System.out.println(a1);
		System.out.println(a2);
		//System.out.println(b);
		System.out.println(c);
		//identityHashCode for literal string
	    String s8 = "India";
		String s7 ="India";
	//both are string and when stored in heap memory since same name java creates single obj only
     	System.out.println(System.identityHashCode(s8));
		System.out.println(System.identityHashCode(s7));
		//identityHashCode for non literal string
		String s9 = "India";
		String s10 = new String("India");
		System.out.println(System.identityHashCode(s9));
		System.out.println(System.identityHashCode(s10));
		//Split by space, split will return array so have to use foreach to print
		String s11 = "Welcome to java class";
		String[] a10 = s11.split(" ");
		for(String arr : a10) {
			System.out.println(arr);
		}
		//Split by l
		String[] a11 = s11.split("l");
		for(String arr1 : a11) {
			System.out.println(arr1);
		}
		//Substring
		String a12 = s11.substring(0,7);
		System.out.println(a12);
		//Vowel and Consonents count
		String s12 = "Welcome";
		s12 = s12.toLowerCase();
		int vowels = 0; int consonants =0;
		
	    for(int i=0;i<s12.length();i++) {
	    	char ch = s12.charAt(i);
	    	if(ch >='a' && ch<='z') {
	    	if(ch=='a' || ch=='e'|| ch=='i' || ch=='o'||ch=='u') {
	    		vowels++;
	    	}
	    	else  {
	    		consonants++;
	    	}
	    	}
	    }
	    System.out.println(vowels);
	    System.out.println(consonants);
	    //count caps, small, number,etc
	    String s13 = "Welcome To Java class @123";
	    int caps =0;
	    int small=0;
	    int num=0;
	    int special=0;
	    for(int i=0;i<s13.length();i++) {
	    char ch1 = s13.charAt(i);
	    if(Character.isLowerCase(ch1)==true) {
	    	small++;
	    } else if(Character.isUpperCase(ch1)) {
            caps++;	    	
	    } else if(Character.isDigit(ch1)) {
	    	num++;
	    } else  {
	    		special++;
	    	}
	    }
	    System.out.println("Caps"+caps);
	    System.out.println("Small"+small);
	    System.out.println("Num"+num);
	    System.out.println("Special"+special);
	    //Replace all vowels char into @
	    String s15 = "Welcome";
	    String s16 = s15.replaceAll("[AEIOUaeiou]", "@");
	    System.out.println(s16);

    
	
	}

}
