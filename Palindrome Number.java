import java.util.*;

class Solution {
    boolean isPalindrome(int X) {
        int og = X;
        int rev = 0;
        while (X > 0) {
            int dig = X % 10;
            rev = rev * 10 + dig;
            X = X / 10;
        }
        return rev == og;
    }
}

class Driver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int param_1 = sc.nextInt();
        boolean ret = new Solution().isPalindrome(param_1);

        if (ret)
            System.out.println("true");
        else
            System.out.println("false");
    }
}
