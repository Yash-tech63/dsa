public class TrapRain {
    public static void main(String[] args){
        int height[]={4,2,0,3,2,5};
        int leftmax=height[0];
        int rightmax=height[height.length-1];
        int left[]=new int[height.length];
        int right[]=new int [height.length];
        for(int i=0;i<height.length;i++){
            leftmax=Math.max(leftmax, height[i]);
            left[i]=leftmax;
        }
        for(int i=height.length-1;i>=0;i--){
            rightmax=Math.max(rightmax,height[i]);
            right[i]=rightmax;
        }
        int ans=0;
        for(int i=0;i<height.length;i++){
 ans+=Math.min(left[i],right[i])-height[i];

        }
        System.out.println(ans);
    }
}
