package video3;             // ek baar me ek hi chlega (public static wale 2 me se ek ko cut krna pdega)
import java.util.*;
public class conditionalstatement {
    // public static void main(String args[]){
    //     Scanner sc = new Scanner(System.in);
    //     int age= sc.nextInt();

    //     if(age > 18){
    //         System.out.println("Adult");
    //     }  else{
    //         System.out.println("Not Adult");
    //     }  
    // }
    public static void main(String args []) {
        Scanner sc = new Scanner(System.in);
        int x =sc.nextInt();

        if ( x % 2== 0) {
            System.out.println("even");
        } else{
            System.out.println("odd");
        }
        sc.close();


    }
}
