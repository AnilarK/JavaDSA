import java.util.*;



public class majorityElement{

    static class Solution {

        public int majorityElement(int[] a){
            int n = a.length;
            int freq = 0;
            int num = 0;

            for(int i=0;i<n;i++){
                if( freq == 0 ){
                    num = a[i];
                    freq = 1;
                } else if( a[i] == num){
                    freq++;
                } else{
                    freq--;
                }
            }

            freq = 0;
            for(int i=0;i<n;i++){
                if(a[i] == num){
                    freq++;
                }
            }

            if( freq + freq <= n){
                num = -1;
            }
            return num;
        }

    }

    public static void main(String []args){

        Scanner sc = new Scanner(System.in);

        int n;
        n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            a[i] = x;
        }


        Solution sol = new Solution();
        int ans = sol.majorityElement(a);

        System.out.println(ans);
    }
}