import java.util.HashMap;

class EvenElement{
    public static void main(String[] args){
        int arr[]={1,2,2,4,4,5,6,7,8,9,4};
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                map.put(arr[i],map.getOrDefault(arr[i], 0)+1);
            }
        }
        int max=0; int ans=-1;
        for(int key:map.keySet()){
            if(map.get(key)>max){
                max = map.get(key);
                ans = key;
            }
            else if(map.get(key)==max){
                ans = Math.min(ans, key);
            }
        }
        System.out.println(ans);
    }
}