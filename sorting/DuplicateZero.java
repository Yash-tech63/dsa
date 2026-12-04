import java.util.Arrays;

public class DuplicateZero {
    public static void main(String[] args) {
        int arr[]={1,2,0,3,0,3,0,4};
        int i=0;
        int j=0;
        int temp[]=new int [arr.length];
        while(j<temp.length){
            if(arr[i]==0){
                temp[j]=arr[i];
                i++;
                j+=2;
            }
            else {
                temp[j]=arr[i];
                i++;
                j++;

            }
        }
        System.out.println(Arrays.toString(temp));
    }
}
