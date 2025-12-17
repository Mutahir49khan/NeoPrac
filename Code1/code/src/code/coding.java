package code;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class coding {

	public static void main(String[] args) {
		System.out.println("hello World ");
	  
		Integer a = 127;
		Integer b = 127;
		
		System.out.println( a==b); //false if its not  from  -128 to 127
		
		//System.out.println("2. find the fisrt non repeating cjarcter from a String");
		
		   String s1="Brajesh kumarrr";
		   
         Optional<Character> de=     s1.chars().
		     mapToObj(c-> (char)c )
		  // .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
		   .collect(Collectors.groupingBy(e->e, LinkedHashMap::new, Collectors.counting()))
		   .entrySet()
		   .stream()
		   .filter(r->r.getValue()>=2).map(Map.Entry::getKey).findFirst();
           System.out.println("2. find the non repeating cjarcter from a String ==  "+de.get());
           
        System.out.println("3.  find the striing is palindrome or not ??");
        
           System.out.println((new StringBuilder("madam").reverse().toString().equals("madam")) ? "is palindrome" : "not plaindrome ");
      //Traditional Approach 
           
         String s3="madam"  ;
         
         System.out.println("_________________________________________");
         System.out.println(checkPalindrome("madam1"));
        
           
           
           
           
           System.out.println("4.  find the number is anagram ??"); 
       int num=153;
  //  boolean result=   String.valueOf(num).chars().mapToObj( Character::getNumericValue).map(d->d*d*d)==num ;
    
       boolean result=  String.valueOf(num)
            .chars()
            .map(Character::getNumericValue)
            .map(d -> d * d * d)
            .sum()==num;
       System.out.println("is anagram or not  ?== " + result  );
       System.out.println("-----------------------------------------------");
    
    
      
          
	}
	public static boolean checkPalindrome(String s3) {
	  int start=0;
	  int end=s3.length()-1;
	  
	   for(int i=0;i<s3.length();i++){
		   
		   if (s3.charAt(start)!=s3.charAt(end)) {
	     
		    System.out.println("not palindrome ");
		    return false;
		   }
        start++;
        end--;
        
        
	   } 
	   return true;
	}
	

}
