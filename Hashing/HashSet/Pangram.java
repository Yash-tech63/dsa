import java.util.*;
class Pangram {
    public boolean checkIfPangram(String sentence) {
        boolean ischeck=false;
        HashSet<Character> set= new HashSet<>();
        for(int i=0;i<sentence.length();i++){
            char ch =sentence.charAt(i);
            set.add(ch);
            
        }
        System.out.println(set);
        if(set.size()==26) ischeck= true;
        return ischeck;
    }
        public static void main(String[] args){
            String sentence="abcdefghijklmnopqrstuvwxyzghgfj";
            Pangram pangram = new Pangram();
            System.out.println(pangram.checkIfPangram(sentence));
        }
    
}