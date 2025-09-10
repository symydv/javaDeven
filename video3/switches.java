package video3;
import java.util.*;
public class switches {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        int button =sc.nextInt();
        switch(button){
            case 1: System.out.println("January");
            break;
            case 2: System.out.println("February");
            break;
            case 3: System.out.println("March");
            break;
            default : System.out.println(" I Slept in class room that day");
        }
        sc.close();

    }
    
}
