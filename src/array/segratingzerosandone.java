package array;

public class segratingzerosandone {
    public static void main(String[] args) {
        int []arr = {0,0,1,0,0,0,1,0};
//        int noofzero =0;
//        int noofone =0;
//        for (int ele : arr){
//            if (ele==0) noofzero++;
//            else noofone++;
//        }
//        for (int i=0;i<arr.length;i++){
//            if (i<noofzero) System.out.print(0+" ");
//            else System.out.print(1+" ");
//        }

        // 2nd method
        int i = 0;
        int j = arr.length-1;
        while (i<j){
            if (arr[i]==0) i++;
            else if (arr[j]==1) j--;
            else if (arr[i]==1 && arr[j]==0){
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
