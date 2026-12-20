package array;

public class missingele {
    public static void main(String[] args) {
        int []arr = {1,2,3,4,6};
        int sum =0;
        int n = arr.length+1;
        int sumofn = n*(n+1)/2;
        for (int ele : arr){
            sum+=ele;
        }
        System.out.println("The missing element is: "+(sumofn-sum));
    }
}
