package video11;
import java.util.*;
public class twoDarrays {
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner( System.in);
    //     int rows = sc.nextInt();
    //     int cols = sc.nextInt();

    //     int [][] numbers = new int [rows][cols];


    //     for (int i=0; i<rows; i++){
    //         for ( int j=0; j<cols; j++){
    //             numbers[i][j] = sc.nextInt();
    //         }

    //     }
        

    //     for (int i=0; i<rows; i++){
    //         for(int j=0; j<cols; j++){
    //             System.out.print(numbers[i][j]+" ");
    //         }
    //         System.out.println();
    //     }
        
    // }
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);
        System.out.print("Enter no. of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter no. of columns: ");
        int cols = sc.nextInt();

        int [][] numbers = new int [rows][cols];

        System.out.print("Enter elements of rows and colmmns: ");
        for (int i=0; i<rows; i++){
            for ( int j=0; j<cols; j++){
                 
                numbers[i][j] = sc.nextInt();
            }
   
        }
        System.out.print(" Enter no. you want to find : ");
        int x= sc.nextInt();
        boolean found = false;
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(numbers[i][j]==x){
                    System.out.println("("+i + "," + j+")"+" is position of "+x);
                    found=true;
                    break;
                }
                   
                }
            }
        if(found == false){
            System.out.println(x + "is not found");
        }
        }
        

      
        
        
    }
   


