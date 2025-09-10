package video3;
import java.util.*;
public class homework {
public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    System.out.print("enter a : ");
    
    int a= sc.nextInt();

    System.out.print("enter b : ");

    int b= sc.nextInt();

    System.out.print("enter operater : ");
    
    String button= sc.next();

    switch (button) {
        case "+" : System.out.println( a+b);
        break;
        case "-" : System.out.println( a-b);
        break;
        case "*" : System.out.println( a*b);
        break;
        case "/" : System.out.println( a/b);
        break;
        case "%" : System.out.println( a%b);
        break;
        default : System.out.print("operater is invailid");
    }
    sc.close();
}
}
