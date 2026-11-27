class CaptalizeFirst{
public static void main(String[] args) {
    String s="hello bhai kese ho at";
    String strArr[]=s.split(" ");
    String ans="";
    for(int i=0;i<strArr.length;i++){
        String word=strArr[i];
        // if(word.length()<=2) ans+=word.toUpperCase();
        ans+=Character.toUpperCase(word.charAt(0))+word.substring(1,word.length()-1)+Character.toUpperCase(word.charAt(word.length()-1))+" " ;
    }
    System.out.println(ans);
}}
