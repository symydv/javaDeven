package revision;
import java.util.*;
public class video10revision {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
       int numbers[]= new int[size];

        for(int i=0; i<size; i++ ){
           numbers [i] =sc.nextInt();
        }
        boolean ascending= true;
        for(int i=0; i<numbers.length-1;i++){
           if(numbers[i]>numbers[i+1]){
            ascending =false;
           }
        }
        if (ascending =true){
            System.out.println("This array is sorted in ascending order.");
        }else{
            System.out.println("This array is not sorted in ascending order.");
        }
    }
}
