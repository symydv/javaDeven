package video8;
import java.util.*;

import video3.elseif;
public class exerciseQue {
    // public static void findAverage(int a, int b, int c) {
    //     int sum =a+b+c;
    //     System.out.println(sum/3);
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("First no: ");
    //     int a = sc.nextInt();
    //     System.out.print("Second no: ");
    //     int b = sc.nextInt();
    //     System.out.print("Third no: ");
    //     int c = sc.nextInt();
    //     findAverage(a, b, c);
    // }


    // public static void printSum(int n){
    //     int sum=0;
    //     for( int i=1; i<=n; i++){
    //         if (i%2 != 0){
    //             sum += i;
    //         }
    //     }
    //     System.out.println(sum);
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("enter n : ");
    //     int n  = sc.nextInt();
    //     printSum(n);
    // }


    // public static void greaterNumber(int a, int b) {
    //     if ( a>b ){
    //         System.out.println(a +" is greater than "+b);
    //     }else{
    //         System.out.println(b +" is greater than "+a);
    //     }
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int a =sc.nextInt();
    //     int b =sc.nextInt();
    //     greaterNumber(a, b);
    //     sc.close();
    // }

    
    // public static double radiusToCircumference(int r) {
    //     double mul = 2*(Math.PI)*r;
    //     return mul;
       
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Write Radius of circle: ");
    //     int r =sc.nextInt();
    //     double cir = radiusToCircumference(r);
    //     System.out.println(cir);
    //     sc.close();
    //    ;
    // }



    // public static void verifyVoterAge(int a){
    //     if ( a>=18){
    //         System.out.println("You are is Eligible to vote.");
    //     }else{
    //         System.out.println("You are not Eligible to vote.");
    //     }
    //     return;
    // }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Age of person: ");
    //     int a =sc.nextInt();
    //     verifyVoterAge(a);
    //     sc.close();
    // }

    // public static void main(String[] args) {
    //     int i =0;
    //     do{
    //         System.out.println(i);    
    //     }while(i<1);
    // }


    // public static void main(String[] args) {
    //     int negNum = 0;
    //     int posNum = 0;
    //     int zeros = 0;
    //     int i = 0;
    //     Scanner num = new Scanner(System.in);
    //      while(i==0){
    //         System.out.println("Enter no. to continue or Enter 5555 to stop :");
            
    //         int n = num.nextInt();
    //         if ( n==5555){
    //            break;
    //         }else if (n>0){
    //             posNum = posNum + 1;
    //         }else if (n==0){
    //             zeros = zeros + 1;
    //         }else if (n<0){
    //             negNum = negNum +1;
    //         }
            
    //      }
    //      System.out.println("Total negative No. : "+ negNum);
    //      System.out.println("Total positive No. : "+ posNum);
    //      System.out.println("Total no. of zeros : "+ zeros);
    //     num.close();
        
    // }


    // public static void calculatePower(int x, int n){
        
    //     if (n >=1) {
    //         int result = 1;
    //         for (int i = 0; i < n; i++) {
    //             result *= x;
    //         }
    //         System.out.println(result);
    //     }
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int x = sc.nextInt();
    //     int n = sc.nextInt();
    //     calculatePower(x, n);
    //     sc.close();
    // }

    // public static  void calculateGreatestCommonDivisior(int x , int y){
    //     int a;
    //     if ( x>y){
    //         a=y;
    //     }else{
    //         a=x;
    //     }
    //     for( int i=a; i>=1; i--){
    //         if(x%a==0 & y%a==0){
    //             System.out.println("Greatest common divisior of "+x+" and "+y+" is "+i);
    //             break;
    //         }
    //     }
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner ( System.in);
    //     System.out.print("Enter First no. : ");
    //     int x = sc.nextInt();
    //     System.out.print("Enter ssecond no. : ");
    //     int y = sc.nextInt();
    //     calculateGreatestCommonDivisior(x, y);
    //     sc.close();
    // }

    // public static void main(String[] args) {
        

    //     Scanner sc = new Scanner( System.in);
    //     System.out.print("Enter no. of terms you want : ");
    //     int n = sc.nextInt();
    //     sc.close();
    //     int a = 0;
    //     int b = 1;
    //     System.out.println(a);
    //     System.out.println(b);
    //     if(n>1){
    //         for(int i = 2; i<=n; i += 2){
    //             a = a+b;
    //             b = a+b;
    //             System.out.println(a);
    //             System.out.println(b);
    //         }
    //     }

    // }
}
