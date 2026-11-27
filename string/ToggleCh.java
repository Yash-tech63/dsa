public class ToggleCh {
    public static void main(String[] args) {
        String s="yash ThakUR";
        String result="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isUpperCase(ch)){
                result+=Character.toLowerCase(ch);
            }
            else{
                result+=Character.toUpperCase(ch);
            }
        }
        System.out.println(result);
        String s1 = "madam MIA Bhai";
        String res = "";
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                res +=(char)(ch-32);
            } else {
                res += (char)(ch+32);
            }

        }
        System.out.println(res);
    
    }}

