public class QuickSort {
    void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
       int findPivot(int arr[],int first,int last){
        int pivot=arr[last];
        int j=first;
        int i=first-1;
        while(j<last){
            if(arr[j]<pivot){
                i++;
                swap(arr,i,j);
            }
            j++;
        }
        i++;
        swap(arr,i,last);
        return i;
    }
    public void quickSort(int arr[],int first,int last){
        if(first>=last) return;
        int pivot=findPivot(arr,first,last);
        quickSort(arr,first,pivot-1);
        quickSort(arr,pivot+1,last);
    }
    public void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args){
        int arr[]={12,11,5,6,9,2,3};
        QuickSort ob= new QuickSort();
        ob.quickSort(arr,0,arr.length-1);
        ob.printArray(arr);
    }
    
}
