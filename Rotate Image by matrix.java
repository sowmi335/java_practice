class Solution {
    public void swap(int[][]matrix,int i,int j,int x,int y){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[x][y];
        matrix[x][y]=temp;
    }
    public void rotate(int[][] matrix) {
        for(int i=0;i<=matrix.length-2;i++){
            for(int j=i+1;j<=matrix.length-1;j++){
                    swap(matrix,i,j,j,i);
            }
        }
        for(int i=0;i<matrix.length;i++){
            int right=matrix[0].length-1;
            int left=0;
            while(left<right){
                int temp=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=temp;
                left++;
                right--;
            }
        }
        }
    }
    //return matrix;
