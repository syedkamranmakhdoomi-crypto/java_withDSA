package array2d;

public class basic {
    public static void main(String[] args) {

        int [][]arr = new int[3][2];
        int [][]brr = {{2,9,3},{1,3,4},{3,8,9}};

        for (int i=0;i<brr.length;i++){
            for (int j=0;j<brr[0].length;j++){
                System.out.print(brr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
