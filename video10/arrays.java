package video10;
import java.util.*;
public class arrays {
    
//     public static void main(String[] args) {
//        int[] marks =new int [3];
//        marks[0] = 93;
//        marks[1] = 92;
//        marks[2] = 91;
//        for( int i=0; i<3; i++){
//         System.out.println(marks[i]);
//        }
//  }


    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int size = sc.nextInt();
    //     int numbers[] = new int [size];


    //     for (int i=0; i<size; i++){
    //         numbers[i] =sc.nextInt();
    //     }
    //     for (int i=0; i<size; i++){
    //         System.out.println(numbers[i]);
    //     }
    // }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int [size];


        for (int i=0; i<size; i++){
            numbers[i] =sc.nextInt();
        }


        int x = sc.nextInt();


        for (int i=0; i<numbers.length; i++){
            if(numbers[i] == x){
                 System.out.println(x+" Found at index : "+i);
            }
        }
    }



   
    
}
