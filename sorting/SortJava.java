import java.util.Arrays;

public class SortJava{
    public static void swap(int colors[],int i,int j){
        int temp=colors[i];
        colors[i]=colors[j];
        colors[j]=temp;
    }
    public static void main(String[] args) {
        int[] colors = new int[]{2, 0, 2, 1, 1, 0};
        int i=0;
            int j=i;
            int k=colors.length-1;
            while(i<=k){
                if(colors[i]==0){
                    swap(colors,i,j);
                   
                    j++;
                    i++;
                }
                else if(colors[i]==2){
                   swap(colors,i,k);
                    k--;
                }
                else{
                    i++;
                }

            }
           
        

System.out.println(Arrays.toString(colors));

    }
}