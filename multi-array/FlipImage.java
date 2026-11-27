public class FlipImage {
    public static void main(String[] args){
        int[][][] arr = {{{1,1,0},{1,0,1},{0,0,0}}, {{1,0,1},{0,1,1},{1,1,0}}};
        for(int i=0;i<arr.length;i++){
            int p=0;
            int q=arr[i].length-1;
            while(p<q){
                int[] temp=arr[i][p];
                arr[i][p]=arr[i][q];
                arr[i][q]=temp;
                q--;
                p++;
            }
        }
         
        System.out.println("Flipped Image");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                for (int k = 0; k < arr[i][j].length; k++) {
                    arr[i][j][k] = arr[i][j][k] == 1 ? 0 : 1;
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();

        
        }
    
    }
        }
        
        }
    
    

