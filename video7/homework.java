package video7;
import java.util.*;
public class homework {
    // public static void checkPrime(int n){
    //     int x = 1;
    //     for(int i = 2; i <= n/2; i++){
    //         if(n%i == 0){
    //             System.out.println(n + " is not a prime number");
    //             x = 0;
    //             return;
    //         }
    //     }
    //     if(x == 1){
    //         System.out.println(n + " is a prime number");
    //     }
    // }
    
    // public static void main(String[] args) {
    //     Scanner sc= new Scanner ( System.in);
    //     int n=sc.nextInt();
    //     checkPrime(n);


    //     sc.close();

    // }




    // public static void checkEven(int n){
    //     int x=1;
       
    //    for(int i=1; i<=n; i++){
    //     if(n%(2*i)==0){
    //         System.out.println(n+" is Even Number");
    //         x=0;
    //         return;
    //     }if( x==1){
    //         System.out.println(n+" is not Even Number");
    //         return;
    //     }
    //    }
    // }
    // public static void main (String[]args){
    //     Scanner sc=new Scanner(System.in);
    //     int n= sc.nextInt();
    //     checkEven(n);
    //     sc.close();
    // }


  
    // public static void calculateProduct(int a ) {
    //     for(int b=0; b<11; b++){
    //         System.out.println(a+"*" +b+" = "+a*b);
    //     }
    // }


    // public static void main(String[]args){
    //      Scanner sc= new Scanner(System.in);
    //       System.out.print("Number of which you want the table: ");
    //     int a= sc.nextInt();
    //     calculateProduct(a);
    //     sc.close();
    // }

    public static void calculateProduct(int a ) {
        for(int b=0; b<11; b++){
            System.out.println(a+"*" +b+" = "+a*b);
        }
    }


    public static void main(String[]args){
         Scanner sc= new Scanner(System.in);
          System.out.print("Number of which you want the table: ");
        int a= sc.nextInt();
        calculateProduct(a);
        sc.close();
    }




  

}
