import java.util.*;

public class ReversePartition {

    static class Solution{

        public void solve(Scanner sc){

            int n = sc.nextInt();
            int m = sc.nextInt();
            int q = sc.nextInt();

            List<Integer> arr = new ArrayList<>();
            for(int i=0;i<n;i++){
                arr.add(sc.nextInt());
            }

            List<Integer> a = new ArrayList<>();
            for(int i=0;i<n;i++){
                a.add(arr.get(i)-arr.get(n-i-1));
            }

            while(q>0){
                int i = sc.nextInt() - 1;
                int val = sc.nextInt();


                q--;
            }

        }
    }

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Solution sol = new Solution();
        while(t>0){
            sol.solve(sc);
            t--;
        }
    }
}