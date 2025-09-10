package video15;

import java.util.*;

public class BitManipulation {
    // get bit = to find what no is on any position
    // set bit = to convert no on any position
    // clear bit = to convert bit to zero
    // update bit = to change bit to its opposite

    
    public static void main(String[] args) {
        // Get Bit
        // int n = 5;
        // int pos = 2;
        // int bitMask = 1<<pos;
        

        // if ((bitMask & n) == 0){
        //     System.out.println("bit was zero");
        // } else {
        //     System.out.println("bit was one");
        // }




        // Set Bit
        // int n = 5;  
        // int pos = 1; 
        // int bitMask = 1<<pos;

        // int newNumber = bitMask | n;
        // System.out.println(newNumber);



        // Clear Bit
        // int n= 5;
        // int pos = 2;
        // int bitMask = 1<<pos;


        // int notBitMask = ~bitMask ;//(not)
        // int newNumber = notBitMask & n;
        // System.out.println(newNumber);



        //Update Bit
        // convert to 1
        // int n = 5;
        // int pos = 1;
        // int bitMask = 1<<pos;

        // int newNumber = bitMask | n;
        // System.out.println(newNumber);

        //covert to 0
        // int n = 5;
        // int pos = 1;
        // int bitMask = 1<<pos;

        // int notBitMask = ~bitMask;
        // int newNumber = notBitMask & n;
        // System.out.println(newNumber);




        Scanner sc= new Scanner(System.in);
        int oper = sc.nextInt();
        // oper=1 : set; oper=0 : clear
        int n = 5;
        int pos = 1;
        int bitMask = 1<<pos;
        if (oper ==1) {
            // set
            int newNumber = bitMask | n;
            System.out.println(newNumber);
       }else{
        //clear
        int newBitMask = ~bitMask;
        int newNumber = newBitMask & n ;
        System.out.println(newNumber);
       }


    }
    
}
