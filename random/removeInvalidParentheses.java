import java.util.*;

static class Solution {

    public int removeInvalidParentheses(String s){
        return s;
    }
}

public class removeInvalidParentheses {

    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();

    Solution sol = new Solution();

    while(t>0){
        String s = sc.next();
        String ans = sol.removeInvalidParentheses(s);
        System.out.println(ans);
        t--;
    }
}