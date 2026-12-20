package array;

public class reverseparticularindex {
    public static void main(String[] args) {
        int []arr = {3,65,89,4,90,67,12,76,45};

        int st_indx = 1;
        int last_indx = arr.length-2;
        while (st_indx<last_indx){
            int temp = arr[st_indx];
            arr[st_indx] = arr[last_indx];
            arr[last_indx] = temp;
            st_indx++;
            last_indx--;
        }
//        for (int k = 0; k <arr.length; k++){
//            System.out.print(arr[k]+" ");
//        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
