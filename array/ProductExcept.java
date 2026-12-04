
import java.util.Arrays;

public class ProductExcept{
    public static void main(String[] args) {
        int arr[]={1,2,3,4};
        int count=0;
        int product=1;
for(int i=0;i<arr.length;i++){
    if(arr[i]==0){
        count++;
    }
    else product=product*arr[i];
}
for(int i=0;i<arr.length;i++){
    if(count>1) arr[i]=0;
    else if(count==1){
        if(arr[i]==0) arr[i]=product;
        else arr[i]=0; 
    }
    else{
        arr[i]=product/arr[i];
    }
}
System.out.println(Arrays.toString(arr));
    }
}