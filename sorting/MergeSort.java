import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int arr1[]={1,2,3,6};
        int arr2[]={3,4,5,5};
        int arr3[]=new int[arr1.length+arr2.length];
        int i,j,k;
        i=j=k=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]) arr3[k++]=arr1[i++];
            else arr3[k++]=arr2[j++];
        }
        while(i<arr1.length){
            arr3[k++]=arr1[i++];
        }
        while(j<arr2.length){
            arr3[k++]=arr2[j++];
        }
        System.out.println(Arrays.toString(arr3));

    }
}
