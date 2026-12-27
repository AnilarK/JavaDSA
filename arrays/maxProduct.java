import java.util.*;

public class maxProduct {

    static class Solution{

        public int maxProduct(int []a){
            int n = a.length;
            int prod1 = 1, prod2 = 1;
            int ans = -999999999;

            for(int i=0;i<n;i++){
                if(a[i]==0){
                    ans = Math.max(ans,0);
                    prod1 = 1;
                    prod2 = 1;
                } else {
                    prod1 = prod1*a[i];
                    ans = Math.max(ans, prod1);
                    ans = Math.max(ans, prod1/prod2);
                    if(prod2>0){
                        prod2 = prod2*a[i];
                    }
                }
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
            int []a = new int[n];

            for(int i=0;i<n;i++){
                a[i] = sc.nextInt();
            }

            int ans = sol.maxProduct(a);
            System.out.println(ans);
            t--;
        }
    }
}
