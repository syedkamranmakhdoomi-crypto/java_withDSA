package array;

public class linearsearch {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int x = 3;
        boolean found = false;
        int indx = -1;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==x){
                found = true;
                indx = i;
                break;
            }
        }
        if (found) System.out.println("element found at index: "+indx);
        else System.out.println("not found");
    }
}
