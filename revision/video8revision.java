package revision;
import java.util.*;

import video3.elseif;
public class video8revision {
  // public static void main(String[] args) {
    
    // StringBuilder a =  "Malyalam";
    // int n= a.length();
    // StringBuilder LowerA = a.toLowerCase();
    // StringBuilder sb = new StringBuilder();

    
    // String newReverse = sb.toString();
    // System.out.println(LowerA);
   
    // if (  == LowerA){
    //     System.out.println(a+" is a Palindrome");
    // }else{
    //     System.out.println(a+" is not a Palindrome");
    // }
    // StringBuilder sb = new StringBuilder("hello");
    //  int n= sb.length();
    // StringBuilder LowerA = sb.toLowercase();


    //     for(int i=0; i<sb.length()/2; i++){
    //         int front = i;
    //         int back = sb.length()-1-i; // 5-1-0=>4


    //         char frontChar = sb.charAt(front);
    //         char backChar = sb.charAt(back);

    //         sb.setCharAt(front, backChar);
    //         sb.setCharAt(back, frontChar);


    //     }
    //     System.out.println(sb);
    
  //   public static boolean isPalindromeString(String text) {
  //       String clean = text.toLowerCase();
  //       String reverse = new StringBuilder(clean).reverse().toString();
  //       return clean.equals(reverse);
  //   } 
  //   public static boolean isPalindromeStringEfficient(String text) {
  //       String clean = text.toLowerCase();
  //       int left = 0;
  //       int right = clean.length() - 1;
  //       while (left < right) {
  //           if (clean.charAt(left) != clean.charAt(right)) {
  //               return false;
  //           }
  //           left++;
  //           right--;
  //       }
  //       return true;
  //   }
  //   public static boolean isPalindromeNumber(int number) {
  //       return isPalindromeString(String.valueOf(number));
  //   }
  // }  
  
  
  // public static void main(String[] args) {
  //   String a =  "Malayalam";
  //   int n= a.length();
  //   String LowerA = a.toLowerCase();
  //   StringBuilder sb = new StringBuilder();
  //   int m =LowerA.length();

    
  //   // String newReverse = sb.toString();
  //   System.out.println(LowerA);
  //   boolean Pallindrome = true;
  //   for(int i=0; i<=m/2; i++){
  //     int j = m-1-i;
  //     System.out.println(i+""+j);
  //     if(LowerA.charAt(i)!=LowerA.charAt(j)){
  //       Pallindrome = false;
  //       break;
  //     }
  //   }
  //   if(Pallindrome ==true){
  //     System.out.println("yes it is a pallindome");
  //   }else{
  //     System.out.println("it is not a pallindome");

  //   }
  // }

  public static void findPower(int x, int n){
   if(n>=1){
    int result =1;
    for(int i=0; i<n; i++){
      result*=x;
    }
    System.out.print(result);
   }
  }
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int x= sc.nextInt();
    int n= sc.nextInt();
    sc.close();
    findPower(x, n);
  }

  

      


}
