package string;

import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        // FIRED & FRIED                  // JUMBLE WORD
        // LATENT & TALENT
        String s1 = "latent";
        String s2 = "talent";
        boolean ans = true;

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for (int i=0;i<arr1.length;i++){
            if (arr1[i]!=arr2[i]){
                ans = false;
            }
        }
        if (ans) System.out.println("true");
        else System.out.println("false");
    }
}
