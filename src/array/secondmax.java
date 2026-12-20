package array;

public class secondmax {
    public static void main(String[] args) {
        int []arr = {2,6,9,8,9};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for (int i=0;i<arr.length;i++){
           if (arr[i]>=max){
               max = arr[i];
           }
        }
        for (int i=0;i<arr.length;i++){
            if (arr[i]>=smax && arr[i]!=max){
                smax = arr[i];
            }
        }
        System.out.println("The second max of element is: "+smax);
    }
}
