import java.util.*;

public class sortColors {

    static class Solution {

        public void swap(int i,int j, int []a){
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }

        public void sortColors(int []a){
            int n = a.length;
            int i = 0;
            int j = n-1;
            int k = 0;

            while(k<=j){
                if(a[k]==2){
                    swap(k,j,a);
                    j--;
                } else if (a[k] == 0){
                    swap(i,k,a);
                    i++; k++;
                } else {
                    k++;
                }
            }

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

            sol.sortColors(a);
            t--;
        }
    }
}
