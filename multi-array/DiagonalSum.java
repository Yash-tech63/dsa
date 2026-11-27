import java.util.*;
class DiagonalSum{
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
        int primaryDiagonalsum=0;
        int secondaryDiagonalsum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(i==j){
                    primaryDiagonalsum+=arr[i][j];
                }
                if(i+j==arr.length-1){
                    secondaryDiagonalsum+=arr[i][j];
                }
            }
        }
        System.out.println("Primary diagonal sum: " + primaryDiagonalsum);
        System.out.println("Secondary diagonal sum: " + secondaryDiagonalsum);
    }
}
                