public class Pallindrome {
    static boolean isPalindrome(String s){
        int i=0; int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        String s="alla";
    //   String rev=" ";
    // //   for(int i=s.length()-1;i>=0;i--){
    // //      rev+=s.charAt(i);
    
    // //     }
    // //     System.out.println(rev);
    System.out.println(isPalindrome(s));

}

}

