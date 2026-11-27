import java.util.*;
class FirstLetter {
    public char repeatedCharacter(String s) {
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)) return ch;
            else set.add(ch);
        }
        return 'a';
    }
    public static void main(String[] args){
        String s = "abccbaacz";
      char ch=new FirstLetter().repeatedCharacter(s);
      System.out.println(ch);        
    }
}