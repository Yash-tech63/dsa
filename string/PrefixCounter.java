public class PrefixCounter {
    public static int Prefix(String[] str,String pref){
        int count=0;
          for(String words:str){
            if(words.startsWith(pref)){
                count++;
            }
          }
      return count;
    }
    public static void main(String[] args) {
        String str[]={"attitude","attention","attribute","altra"};
        String pref="at";
        System.out.println(Prefix(str, pref));
    }
}
