
import java.util.*;

public class SortPeople {
    public static void main(String[] args) {
        String names[]={"yash","ravi","raj","munnu"};
        int heights[]={160,165,125,130};
        HashMap<Integer,String>map= new HashMap<>();
        for(int i=0;i<names.length;i++){
            map.put(heights[i],names[i]);
        }
        System.out.println(map);
        Arrays.sort(heights);
        String result[]=new String[names.length];
        int j=0;
        for(int i=heights.length-1;i>=0;i--){
            result[j]=map.get(heights[i]);
            j++;
        }
        for(String s:result){
            System.out.print(s+", ");
        }
    //    System.out.println(String.join(", ", result));
    }}

