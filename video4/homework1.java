package video4;


import java.util.*;


public class homework1 { 
    public static void main (String args []) {
        // Scanner sc =new Scanner(System.in) ; 
        // int n = sc.nextInt();
        // for (int i = 0 ; i<=n ; i = i+1 ) {
        //     if( i %2 ==0){
        //         System.out.println(i);
        //     }
        // }
        // sc.close();
        Scanner sc = new Scanner(System.in);
        System.out.println("Press 1 to enter marks or 0 to stop");
        int button =sc.nextInt();
        
        switch( button){
            case 1: {
                int marks =sc.nextInt();
                if (marks >= 90){
                    System.out.println("This is Good");
                }else if(marks>=60){
                    System.out.println("This is also Good ");
                }else if(marks>=0){
                    System.out.println("This is Good as Well");
                }
                break;
            }
            case 0: {
                System.out.println("press 1 to continue");
            }
            break;
            
        }
        sc.close();
    }
    
}
