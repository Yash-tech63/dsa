import java.util.Scanner;

class Anagram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        Boolean isAnagram=true;
        String str2=sc.nextLine();
        int arr[]=new int[65536];
         if(str1.length()!=str2.length()){
            isAnagram=false;
            
        }
        for(int i=0;i<str1.length();i++){
             char ch=str1.charAt(i);
          arr[ch]+=1;
        }
        for(int i=0;i<str2.length();i++){
            char ch = str2.charAt(i);
            arr[ch]-=1;
        }
       
        for(int i=0;i<arr.length;i++){
                 if(arr[i]!=0){
                    isAnagram=false;
                    break;
                 }
        }
        System.out.println(isAnagram);
    }
}
