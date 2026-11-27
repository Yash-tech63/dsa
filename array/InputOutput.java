
import java.util.Arrays;
import java.util.Scanner;

class InputOutput{
     public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the size of array : ");
         int n=sc.nextInt();
         int [] arr;
         String [] arr2;
         arr=new int[n];
         for(int i=0;i<arr.length;i++){
         arr[i]=sc.nextInt();
         }
         System.out.println(Arrays.toString(arr));
         arr2=new String[n]; 
         System.out.println("enter the elements of array 2");
         for(int i=0;i<arr2.length;i++){
            arr2[i]=sc.nextLine();
         }
         for(String temp:arr2){
            System.out.println(temp+" ");
         }

     }}
