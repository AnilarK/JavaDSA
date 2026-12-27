import java.util.*;


public class maxSubArray {

    static class Solution {

        public int maxSubArray(int[] a){
            int n = a.length;
            int ans = -999999999;
            int sum = 0;

            for(int i=0;i<n;i++){
                sum += a[i];
                ans = Math.max(ans,sum);
                sum = Math.max(0,sum);
            }

            return ans;
        }

    }

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            a[i] = x;
        }

        Solution sol = new Solution();
        System.out.println(sol.maxSubArray(a));

    }
}
