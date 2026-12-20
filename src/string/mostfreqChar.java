package string;

import java.util.Arrays;

public class mostfreqChar {
    public static void main(String[] args) {
        String s = "kamran";
        char []arr = s.toCharArray();
        Arrays.sort(arr);

//        int maxfreq = -1;
//        char ans = s.charAt(0);

//        for (int i=0;i<s.length();i++){
//            int freq =1;
//            char ch = s.charAt(i);
//            for (int j=i+1;j<s.length();j++){
//                if (s.charAt(j)==ch){
//                    freq++;
//                    ans = arr[i];
//                }
//            }
//            if (freq>maxfreq){
//                maxfreq = freq;
//                ans = ch;
//            }
//            else if (freq==maxfreq && ch<ans){
//                ans = ch;
//            }
//        }

//        // BEST METHOD
//        int i = 0;
//        int j = 0;
//        while (j<s.length()){
//            if (arr[i]==arr[j]) j++;
//            else {
//                int freq = j-i;
//                if (freq>maxfreq){
//                    maxfreq = freq;
//                    ans = arr[i];
//                }
//                i = j;
//            }
//        }
//        int freq = j-i;
//        if (freq>maxfreq){
//            maxfreq = freq;
//            ans = arr[i];
//        }

        // 3rd method
        int []freq = new int[26];
        for (int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int idx = ch-'a';
            freq[idx]++;
        }
        int maxfreq =0;
        char ans = s.charAt(0);
        for (int i=0;i<26;i++){
            if (freq[i]>maxfreq){
                maxfreq = freq[i];
                ans = (char) (i + 97);
            }
        }
        System.out.println(ans);
    }
}
