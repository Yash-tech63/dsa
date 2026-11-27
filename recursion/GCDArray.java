class GCDArray {
    public static int GCD(int a,int b){
        if(b==0) return a;
        return GCD(b,a%b);

    }
    public static void main(String[] args) {
      int arr []={3,6,9,27};
      int ans=arr[0];
      for(int i=0;i<arr.length;i++){
          ans=GCD(ans,arr[i]);
      }
        System.out.println(ans);
    }
}
