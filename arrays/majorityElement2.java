import java.util.*;

public class majorityElement2 {

    static class Solution {
        public List<Integer> majorityElement(int[] a){
            int n = a.length;
            int num1 = 0, freq1 = 0;
            int num2 = 0, freq2 = 0;

            for(int i=0;i<n;i++){
                if (num1 == a[i]){
                    freq1++;
                } else if( num2 == a[i]){
                    freq2++;
                } else if(freq1 == 0){
                    num1 = a[i];
                    freq1 = 1;
                } else if (freq2 == 0){
                    num2 = a[i];
                    freq2 = 1;
                }  else{
                    freq1--;
                    freq2--;
                }

            }

            freq1 = 0;
            freq2 = 0;

            for(int i=0;i<n;i++){
                if(a[i]==num1){freq1++;}
                else if(a[i]==num2){freq2++;}
            }

            List<Integer> ans = new ArrayList<>();
            if(freq1 > n/3){
                ans.add(num1);
            }

            if(freq2 > n/3){
                ans.add(num2);
            }

            return ans;
        }
    }


    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        Solution sol = new Solution();

        while(t>0){

            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                a[i] = x;
            }

            List<Integer> ans = sol.majorityElement(a);

            System.out.println(ans);

            t--;
        }
    }
}
