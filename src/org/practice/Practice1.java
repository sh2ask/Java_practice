package org.practice;

public class Practice1 {

public static void main(String[] args) {
String s = "WelComeToJava";
int count1 =0;
int count2=0;
StringBuilder sb = new StringBuilder();
	
	for(int i=0; i<s.length();i++) {
		char ch = s.charAt(i);
         if(Character.isUpperCase(ch)){
        	 
        	 sb.append(Character.toLowerCase(ch));
        	  count1++;
        	
         }else if(Character.isLowerCase(ch)) {
        	 sb.append(Character.toUpperCase(ch));
        	 count2++;
        	 
         } else {
        	 sb.append(ch);
         }
		
	}
//	for(int i =0; i<s12.length(); i++) {
//		char b12 = s12.charAt(i);
//		if(Character.isUpperCase(b12)) {
//			sb.append(Character.toLowerCase(b12));
//		}else {
//			sb.append(Character.toUpperCase(b12));
//		}
//		
//		}
	System.out.println(sb.toString());
	System.out.println(s);
	System.out.println(sb);
	System.out.println("Lowercase count is "+count1);
	System.out.println("Uppercase count is "+count2);
}

}
