package video7;
import java.util.*;
public class que2 {
    public static int calculateProduct(int a, int b){
        int product = a*b;
        return product;
    }
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("a = ");
        int a= sc.nextInt();
        System.out.print("b = ");
        int b= sc.nextInt();
        int product = calculateProduct(a,b);
        System.out.print("Product of two numbers is: "+product);
    }
}
