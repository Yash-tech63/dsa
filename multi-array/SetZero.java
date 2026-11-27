class SetZero{
    public static void main(String[] args){
         int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        boolean[] rowMarker = new boolean[matrix.length];
        boolean[] colMarker = new boolean[matrix[0].length];
        System.out.println("Original matrix");
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]==0){
                    rowMarker[i] = true;
                    colMarker[j] = true;
                }
            }
        }

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                if(rowMarker[i] || colMarker[j]){
                    matrix[i][j] = 0;
                }
            }
        }

        System.out.println("Matrix after setting zeros");
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}