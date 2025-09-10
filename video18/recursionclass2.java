package video18;
import java.util.*;

public class recursionclass2 {
    // public static void  towerOfHanoi(int n, String src, String helper,  String dest){
    //     if(n==1){
    //         System.out.println("transfer disk "+n+" from "+ src +" to "+dest);
    //         return;
    //     }

    //     towerOfHanoi(n-1, src, dest, helper);
    //     System.out.println("transfer disk "+n+" from "+ src +" to "+dest);
    //     towerOfHanoi(n-1 , helper,  src,  dest);

    // }

    // public static void main (String[] args){
    //     Scanner sc = new  Scanner(System.in);
    //     int n=sc.nextInt();
    //     towerOfHanoi(n,"s","H","D");
    // }


    // public static void reverseString(String X ,int idx) {
    //     if(idx ==0){
    //         System.out.println(X.charAt(idx));
    //         return;
    //     }
    //     System.out.print(X.charAt(idx));
    //     reverseString(X,idx-1);
    // }
    // public static void main(String[] args) {
    //     String X ="abcd";
    //     reverseString(X, X.length()-1);
    // }


    // public static int first = -1;
    // public static int last = -1;
    
    // public static void occurance(String str,int idx , char element){
    //     if(idx == str.length()){
    //         System.out.println(first);
    //         System.out.println(last);
    //         return;
    //     }

    //     char currChar= str.charAt(idx);
    //     if(currChar == element){
    //         if(first == -1){
    //             first = idx;
    //         } else{
    //             last =idx;
    //         }
    //     }
    //     occurance(str, idx+1, element);
    // }
    // public static void main(String[] args) {
    //     String str = "abaacdaefaa";
    //     occurance(str, 0 , 'a');
    // }

    // public static boolean isSorted(int arr[], int idx ){
    //     if(idx == arr.length-1){
    //         return true; 
    //     }

    //     if(arr[idx]>arr[idx+1]) {
    //         return isSorted(arr, idx+1);
    //     }else{
    //         return false;
    //     }
    // }
    // public static void main(String[] args) {
    //     int arr[] = {5, 3, 1};
    //     System.out.println(isSorted(arr, 0));
        
        
    // }


    // public static void moveAllX( String str, int idx, int count, String newString){
    //     if(idx == str.length()){
    //         for(int i=0; i<count; i++){
    //             newString +='x';
    //         }
    //         System.out.println(newString);
    //         return;
    //     }
        
    //     char currChar = str.charAt(idx);
    //     if(currChar=='x'){
    //         count++;
    //         moveAllX(str, idx+1, count, newString);
    //     }else{
    //         newString+= currChar;
    //         moveAllX(str, idx+1, count, newString);
    //     }


    // }
    // public static void main(String[] args) {
    //     String str = "axbcxxdx";
    //     moveAllX(str, 0, 0, "");
    // }
    
    // public static boolean[]map = new boolean[25];

    // public static void removeDuplicates(String str, int idx, String newString){
    //     if(idx== str.length()){
    //         System.out.println(newString);
    //         return;
    //     }
        
    //     char currChar= str.charAt(idx);
    //     if(map[currChar -'a']){
    //         removeDuplicates(str, idx+1, newString);
    //     }else{
    //         newString+= currChar;
    //         map[currChar -'a']=true;
    //         removeDuplicates(str, idx+1, newString);
    //     }
    // }
    // public static void main(String[] args) {
    //     String str ="abbccda";
    //     removeDuplicates(str, 0, "");

    // }



    // public static void subSequences(String str ,int idx , String newString){
    //     if(idx == str.length()){
    //         System.out.println(newString);
    //         return;
    //     }
    //     char currChar = str.charAt(idx);

    //     //to be
    //     subSequences(str, idx+1, newString+currChar);


    //     //not to be
    //     subSequences(str, idx+1, newString);
    // }
    // public static void main(String[] args) {
    //     String str ="abc";
    //     subSequences(str, 0, "");
    // }



    // public static void subSequences(String str ,int idx , String newString, HashSet<String> set){
    //     if(idx == str.length()){
    //        if(set.contains(newString)){
    //         return;
    //        }else{
    //         System.out.println(newString);
    //         set.add(newString);
    //         return;
    //        }
    //     }
    //     char currChar = str.charAt(idx);

    //     //to be
    //     subSequences(str, idx+1, newString+currChar, set);


    //     //not to be
    //     subSequences(str, idx+1, newString, set);
    // }
    // public static void main(String[] args) {
    //     String str ="aaa";
    //     HashSet<String> set = new HashSet<>();
    //     subSequences(str, 0, "", set);
    // }



    // public static String []  keypad ={".", "abc", "def", "ghi", "jkl","pqrs","tu", "vwx", "yz"};
    // public static void printComb(String str, int idx, String combination) {
    //     if(idx == str.length()) {
    //         System.out.println(combination);
    //         return;
    //     }
    //     char currChar =  str.charAt(idx);
    //     String mapping = keypad[currChar - '0'];

    //     for(int i=0; i<mapping.length(); i++) {
    //         printComb(str, idx+1, combination+mapping.charAt(i));
    //     }
    // }
    // public static void main(String[] args) {
    //     String str = "23";
    //     printComb(str, 0, "");
    // }
}
