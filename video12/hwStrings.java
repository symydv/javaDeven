package video12;
import java.util.*;

public class hwStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int size = sc.nextInt();
        String array[] = new String[size];
        int totlength = 0;


        for(int i=0; i<size; i++)  {
            array[i] = sc.next();
            totlength += array[i].length();

        }
        System.out.println(totlength);
    }



    // public static void main(String[] args) {
    //     Scanner sc = new Scanner (System.in);
    //     String orignal = sc.next();
    //     String result = "";



    //     for(int i=0; i<orignal.length(); i++){
    //         if(orignal.charAt(i) == 'e'){
    //             result += 'i';
    //         }else{
    //             result +=orignal.charAt(i);
    //         }
    //     }
    //     System.out.println(result);
    // }





   


//  public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         String email = sc.next();
        

//         for(int i=0; i<email.charAt(i); i++){
//             if(email.charAt(i) == '@'){
//                 break;
//             }
//             System.out.print(email.charAt(i));
//          }
//     }


}

