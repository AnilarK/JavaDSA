import java.util.*;

public class trafficSignal{
    static class Solution{
        public String trafficSignal(int num){
            if(num == 0){
                return "Green";
            } else if(num == 30){
                return "Orange";
            } else if(num >30 && num<=90){
                return "Red";
            } else {
                return "Invalid";
            }
        }
    }

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        Solution sol = new Solution();

        while(t>0){
            int num = sc.nextInt();
            String ans = sol.trafficSignal(num);
            System.out.println(ans);
            t--;
        }
    }
}