package video17;
import java.util.*;
public class recursionclass1 {
    // public static void printSum(int a, int n,  int sum){
        
    //     if(a==n){
    //         sum+=a;
    //         System.out.println(sum);
    //         return;
    //     } 
    //     sum+=a;
    //     printSum(a+1,n,sum);
        
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n =sc.nextInt();
       
    //     printSum(1,n,0);
    // }
    // public static int calcFactorial(int n){
    //     if (n ==1){
    //         return 1;
    //     }
    //     int fact_nm1 =calcFactorial(n-1);
    //     int fact_n= n* fact_nm1;
    //     return fact_n;

    // }

    // public static void main(String[] args) {
    //     int n =5;
    //     int ans = calcFactorial(n);
    //     System.out.println(ans);
    // }

    // public static void fibonacci(int a ,int b,int n){
    //     if (n==0){
    //         return;
    //     }
    //     int c = a+b;
    //     System.out.println(c);
    //     fibonacci(b, c, n-1);
        
    // }

    // public static void main (String args[]){
    //     int a=0, b=1;
    //     System.out.println(a);
    //     System.out.println(b);
    //     int n =13;
    //     fibonacci(a,b,n-2);
    // }


    // public static int calcPower(int x, int n){
    //     if(n==0){
    //         return 1;
    //     }
    //     if (x==0){
    //         return 0;
    //     }
    //     int xPownm1= calcPower(x, n-1);
    //     int xPown = x* xPownm1;
    //     return xPown;
    // }
    // public static void main(String[] args) {
    //     int x =2,   n=5 ;
    //     int ans = calcPower(x,n);
    //     System.out.println(ans);
    // }





    // calculate x^n (stack hight = logn)
    public static int calcPower(int x, int n ){
        if (n==0){
            return 1 ;
        }
        if (x==0){
            return 0;
        }
        //if n is even
        if (n%2 ==0){
           return calcPower(x, n/2) * calcPower(x, n/2);
        }else{// odd
            return calcPower(x, n/2) * calcPower(x, n/2) * x;
        }
        
    }
    public static void main(String[] args) {
       int x=2,  n=5 ;
       int ans = calcPower(x, n);  
       System.out.println(ans);
    }
}


