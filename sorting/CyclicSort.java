public class CyclicSort {
     public void swap(int arr[],int i,int j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    public void cyclicSort(int arr[]){
       
        int i=0;
        while(i<arr.length){
            int correctIndex=arr[i]-1;
            if(arr[i]!=arr[correctIndex]){
                swap(arr,i,correctIndex);
            }
            else{
                i++;
            }
        }
      
    }
      public void printArray(int arr[]){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
        }
        public static void main(String[] args){
            int arr[]={3,5,2,1,4,6};
            CyclicSort ob= new CyclicSort();
            ob.cyclicSort(arr);
            ob.printArray(arr);
        }
}
