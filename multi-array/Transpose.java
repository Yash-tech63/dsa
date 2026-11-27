import java.util.*;
class Transpose{
    public static void main(String[]  args){
        Scanner sc= new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        int[][]arr=new int[m][n];
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                arr[row][col]=sc.nextInt();
            }
        }
       
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
             System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
       System.out.println("Transpose of matrix");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
             System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
       
    }
}
    