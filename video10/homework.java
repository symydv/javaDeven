package video10;
import java.util.*;
public class homework {
    // public static void main(String[] args) {
    //    Scanner sc = new Scanner(System.in);
    //    int size = sc.nextInt();
    //    String names[] = new String[size];

    //    for(int i=0; i<size; i++){
    //      names[i]=sc.next();
    //    }
    //    for(int i=0; i<names.length; i++){
    //     System.out.println("name "+(i+1) +" is  : "+ names[i]);
    //    }
    // }
    


    // public static void main(String[] args) {
        
    //     int numbers[] = {1, 2, 78, -3, 0, 5};

    //     int min = Integer.MAX_VALUE ;
    //     int max = Integer.MIN_VALUE ;
    //     for ( int i=0; i<numbers.length; i++){
    //         if ( numbers[i]< min){
    //             min = numbers[i];
    //         }
    //         if (numbers[i]> max){
    //             max = numbers[i];
    //         }
    //     }
    //     System.out.println(max +" is maximum value ");
    //     System.out.println(min +" is minimum value ");
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int [size];
        for (int i=0; i<size; i++){
            numbers[i]=sc.nextInt();
        }
        boolean isSorted = true;
        for (int i = 0; i < numbers.length - 1; i++) {
            if (numbers[i] > numbers[i + 1]) {
            isSorted = false;
            break;
            }
        }
        if (isSorted) {
            System.out.println(numbers+" is sorted in ascending order");
        } else {
            System.out.println(numbers+" is not sorted in ascending order");
        }
        
    }
}
