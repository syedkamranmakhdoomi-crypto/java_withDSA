package time_complexity;

public class duplicate {
    public static void main(String[] args) {
//        int []arr = {1,2,3,4,5,4};
//        boolean found = false;
//        int ele = 0;
//        for (int i=0;i<arr.length;i++){
//            for (int j=i+1;j<arr.length;j++){
//                if (arr[i]==arr[j]){
//                    found = true;
//                    ele = arr[i];
//                    break;
//                }
//            }
//        }
//        if (found) System.out.println("duplicate element "+ele);
//        else System.out.println("Not duplicate element");

        // 2nd method
//        int []arr = {5,1,3,4,2,4};
//        int n = arr.length;
//        boolean []flag = new boolean[n+1];
//        for (int i=0;i<n;i++){
//            int ele = arr[i];
//            if (flag[ele] == true) {
//                System.out.println(arr[i]);
//            }else flag[ele] = true;
//        }


        // 3rd method --> best method
        int []arr ={5,1,3,4,2,4};
        int n = arr.length-1;
        int sumofn = n*(n+1)/2;
        int sum =0;
        for (int i=0;i<=n;i++){
            sum+=arr[i];
        }
        System.out.println("The missing element is: "+(sum-sumofn));
    }
}
