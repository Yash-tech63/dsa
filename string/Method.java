
import java.util.Arrays;

class Method{
    public static void main(String[] args){
        String s="yash thakur";
        System.out.println(s.length());
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(s.trim());
        System.out.println(s.substring(4));
        System.out.println(s.startsWith("ya"));
        System.out.println(s.endsWith("au"));
        System.out.println(s.strip());
System.out.println(s.charAt(6)); 
String str[]=s.split(" ");
for(String temp:str ) {
    System.out.println(temp);
}
char ch[]=s.toCharArray();
System.out.println(Arrays.toString(ch));
System.out.println(s.replace("y", "j"));
 
   }
}