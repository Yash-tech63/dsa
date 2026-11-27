
class MaximumWord {
    public static void main(String[] args) {
      String arr[]={"yash bhai","hello bhai","ahmad bhai","or bhai kese ho aap"};
      int max =0;
      for(int i=0;i<arr.length;i++){
          String word[] =arr[i].split(" ");
          if(word.length>max)
              max= word.length;
      }
        System.out.println(max);
    }
}
