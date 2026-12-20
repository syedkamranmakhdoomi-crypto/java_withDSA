package array2d;

import java.util.ArrayList;

public class arraylist2d {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(3); a.add(13); a.add(36); a.add(132);
        ArrayList<Integer> b = new ArrayList<>();
        b.add(32); b.add(98); b.add(45); b.add(66);
        ArrayList<Integer> c = new ArrayList<>();
        c.add(23); c.add(97); c.add(126); c.add(65);

        ArrayList< ArrayList <Integer>> arr = new ArrayList<>();
        arr.add(a); arr.add(b); arr.add(c);

//        System.out.println(arr);

//        for (int i=0;i<arr.size();i++){
//            for (int j=0;j<arr.get(i).size();j++){
//                System.out.print(arr.get(i).get(j)+" ");
//            }
//            System.out.println();
//        }

        for (ArrayList<Integer> list : arr){
            for (int ele : list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }

}
