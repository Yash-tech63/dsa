import java.util.*;
class JewelsandStones{
    public static void main(String[] args){
        String jewels="acca";
        String stones="abaxcaacbhsa";
        HashSet<Character>set= new HashSet<>();
        int count=0;
        ArrayList<Character>list=new ArrayList<>();
        for(int i=0;i<jewels.length();i++){
            char ch=jewels.charAt(i);
            set.add(ch);
        }
        for(int i=0;i<stones.length();i++){
            char ch=stones.charAt(i);
            list.add(ch);

        if(set.contains(ch)==list.contains(ch)){
            count++;
        }
        }
        System.out.println(count);

    }
}